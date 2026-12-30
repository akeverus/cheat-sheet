package com.cheatsheet.quiz.infrastructure.render;

import com.cheatsheet.quiz.config.app.AppProperties;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Element;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class MarkdownRenderServiceTest {

    private MarkdownRenderService service;

    @BeforeEach
    void setUp() {
        AppProperties props = new AppProperties();
        props.getSearch().setPreviewMaxLength(200);
        service = new MarkdownRenderService(props);
    }

    @Test
    void restoresLegacyMcqFenceWithoutSwallowingSections() {
        String stored = """
                **Развёрнутое объяснение.** Обоснование.

                **Пример.** ```kotlin
                val result = await()
                ```
                Итог примера.

                **Когда применять.** В обработчике.

                **Подводные камни.** Отмена.

                **Связанные вопросы.** [[coroutines]]
                """;
        String canonical = stored.replace("**Пример.** ```", "**Пример.**\n\n```");
        var original = Jsoup.parseBodyFragment(service.toHtml(stored));
        assertThat(original.select("pre code").text()).contains("Когда применять");

        String html = service.toOptionExplanationHtml(stored);
        var body = Jsoup.parseBodyFragment(html).body();
        assertThat(body.select("pre code.language-kotlin")).extracting(Element::wholeText)
                .containsExactly("val result = await()\n");
        assertThat(body.select("p").eachText()).contains("Итог примера.", "Когда применять. В обработчике.",
                "Подводные камни. Отмена.", "Связанные вопросы. coroutines");
        assertThat(html).isEqualTo(service.toHtml(canonical))
                .isEqualTo(service.toOptionExplanationHtml(canonical))
                .isEqualTo(service.toOptionExplanationHtml(stored));
    }

    @Test
    void leavesFenceLikeTextInCodeAndOutsideTheLegacyShape() {
        String broken = """
                **Развёрнутое объяснение.** Обоснование.

                **Пример.** ```kotlin
                val result = await()

                **Когда применять.** В обработчике.
                """;
        String literal = broken.replace("Обоснование.", "Обоснование.\n\n````markdown") + "````\n";
        for (String markdown : new String[] {
                broken,
                broken.replace("**Пример.** ```", "**Пример.** В обработчике. ```") + "```\n",
                broken + "```\n",
                literal,
                "**Пример.** ```kotlin\nval result = await()\n```"
        }) {
            assertThat(service.toOptionExplanationHtml(markdown)).isEqualTo(service.toHtml(markdown));
        }
    }

    @Test
    void preservesNestedFencesAndWikiSyntaxInDifferentCodeSpans() {
        String nested = "```mermaid\nA --> B[[x]]\n```\n";
        String markdown = "````markdown\n" + nested + "````\n\n    [[indented]]\n\n``a ` [[b]]`` [[topic]]";

        var body = Jsoup.parseBodyFragment(service.toHtml(markdown)).body();

        assertThat(body.select("code")).extracting(Element::wholeText)
                .containsExactly(nested, "[[indented]]\n", "a ` [[b]]");
        assertThat(body.select(".mermaid")).isEmpty();
        assertThat(body.expectFirst("a").attr("href")).isEqualTo("/theory?topic=topic");
    }

    @Test
    void linksOnlyProseAndKeepsCodeAsEscapedText() {
        String literal = "[[0]] List<T> & <script>alert(1)</script> &lt;";
        String markdown = "См. [[topic|тема]] и `" + literal + "`.\n\n```html\n" + literal + "\n```";

        var body = Jsoup.parseBodyFragment(service.toHtml(markdown)).body();

        assertThat(body.select("a")).hasSize(1);
        assertThat(body.expectFirst("a").attr("href")).isEqualTo("/theory?topic=topic");
        assertThat(body.expectFirst("a").text()).isEqualTo("тема");
        assertThat(body.expectFirst("p code").wholeText()).isEqualTo(literal);
        assertThat(body.expectFirst("pre code").wholeText()).isEqualTo(literal + "\n");
        assertThat(body.select("code *")).isEmpty();
    }

    @Test
    void rendersPlainMarkdownToHtml() {
        String html = service.toHtml("**bold** and *italic*");

        assertThat(html).contains("<strong>bold</strong>");
        assertThat(html).contains("<em>italic</em>");
    }

    @Test
    void rendersWikiLinkWithExplicitLabel() {
        String html = service.toHtml("Подробнее в [[java-string-interview|вопросах по Java String]].");

        assertThat(html).contains("href=\"/theory?topic=java-string-interview\"");
        assertThat(html).contains(">вопросах по Java String</a>");
    }

    @Test
    void rendersBareWikiLinkWithSlugAsLabel() {
        String html = service.toHtml("См. [[java-collections-interview]].");

        assertThat(html).contains("href=\"/theory?topic=java-collections-interview\"");
        assertThat(html).contains(">java-collections-interview</a>");
    }

    @Test
    void stripsScriptTagsFromOutput() {
        String html = service.toHtml("Hello <script>alert(1)</script> world");

        assertThat(html).doesNotContain("<script");
        assertThat(html).doesNotContain("alert(1)");
    }

    @Test
    void preservesCodeFenceLanguageClass() {
        String html = service.toHtml("```java\nint x = 1;\n```");

        assertThat(html).contains("<code class=\"language-java\">");
    }

    @Test
    void convertsMermaidFenceToDiagramDiv() {
        // Mermaid возвращён (2026-06-17): блок ```mermaid``` оборачивается в
        // <div class="mermaid"> для рендера mermaid.js; окружающая проза цела.
        String html = service.toHtml("Текст до.\n\n```mermaid\ngraph TD; A-->B;\n```\n\nТекст после.");

        assertThat(html).contains("<div class=\"mermaid\">");
        assertThat(html).contains("graph TD");
        assertThat(html).contains("A--&gt;B");
        assertThat(html).contains("Текст до");
        assertThat(html).contains("Текст после");
    }

    @Test
    void preservesNewlinesInMermaidSource() {
        // Регрессия: Jsoup prettyPrint схлопывал переводы строк в mermaid-источнике
        // в пробелы → mermaid.js не мог распарсить многострочную диаграмму.
        String md = "Описание.\n\n```mermaid\nflowchart LR\n    A --> B\n    B --> C\n```\n\nИтог.";
        String html = service.toHtml(md);

        assertThat(html).contains("<div class=\"mermaid\">");
        // statements должны остаться на разных строках (а не «flowchart LR A --> B B --> C»)
        assertThat(html).contains("flowchart LR\n");
        assertThat(html).doesNotContain("flowchart LR     A");
        assertThat(html).contains("Описание");
        assertThat(html).contains("Итог");
    }

    @Test
    void escapesBrTagInsideMermaidSoLineBreaksSurviveTextContent() {
        // <br/> в подписях узлов mermaid обязан доехать до клиента ЛИТЕРАЛЬНЫМ текстом:
        // mermaid-renderer.js берёт источник через el.textContent, а реальный DOM-<br>
        // даёт пустую строку → «Atomicity<br/>Всё» схлопывалось в «AtomicityВсё».
        // Эскейпим в сущность &lt;br/&gt; — mermaid сам рисует перенос.
        String html = service.toHtml("```mermaid\nflowchart TD\n  T --> A[Atomicity<br/>Всё или ничего]\n```");

        assertThat(html).contains("<div class=\"mermaid\">");
        assertThat(html).contains("Atomicity&lt;br/&gt;Всё или ничего");
        // Реального <br>-элемента в источнике диаграммы быть не должно — иначе
        // textContent снова схлопнет подпись.
        assertThat(html).doesNotContain("<br>");
        assertThat(html).doesNotContain("<br/>");
    }

    @Test
    void escapesClassDiagramStereotypeSoItSurvivesTextContent() {
        // <<interface>> в class-диаграммах mermaid обязан доехать до клиента литералом:
        // без эскейпа jsoup разворачивает мнимый элемент <interface> и <<interface>>
        // схлопывается в «<>», ломая стереотип узла.
        String md = "```mermaid\nclassDiagram\n    class Builder {\n        <<interface>>\n        buildPartA()\n    }\n```";
        String html = service.toHtml(md);

        assertThat(html).contains("<div class=\"mermaid\">");
        assertThat(html).contains("&lt;&lt;interface&gt;&gt;");
        assertThat(html).doesNotContain("&lt;&gt;");
    }

    @Test
    void escapesInlineFormattingTagsInsideMermaidSoBoldItalicSurvive() {
        // <b>/<i> в подписях узлов (STAR-мнемоника «<b>S</b>ituation») mermaid рендерит
        // жирным/курсивом через htmlLabels — но только если доедут литералом. Без эскейпа
        // el.textContent снимает разметку → плоский текст. Эскейпим сами теги в сущности;
        // generic-типы (List<items>) НЕ трогаем — не в whitelist.
        String md = "```mermaid\nflowchart TD\n  A[\"<b>S</b>ituation<br/><i>детали</i>\"]\n  P->>W: write(List<items>)\n```";
        String html = service.toHtml(md);

        assertThat(html).contains("<div class=\"mermaid\">");
        assertThat(html).contains("&lt;b&gt;S&lt;/b&gt;ituation");
        assertThat(html).contains("&lt;i&gt;детали&lt;/i&gt;");
        // Реальных <b>/<i>-элементов в источнике диаграммы быть не должно.
        assertThat(html).doesNotContain("<b>");
        assertThat(html).doesNotContain("<i>");
    }

    @Test
    void rendersStrikethrough() {
        // ~~SPA~~ (устарел) в сравнительных таблицах должен зачёркиваться, а не
        // показывать литеральные тильды.
        String html = service.toHtml("Клиент: ~~SPA~~ (устарел)");

        assertThat(html).contains("<del>SPA</del>");
        assertThat(html).doesNotContain("~~");
    }

    @Test
    void rendersTaskListAsDisabledCheckboxes() {
        // GFM чек-лист (- [ ] / - [x]) — например security-чек-лист TLS — должен
        // рендериться чекбоксами, а не литеральными «[ ]»/«[x]».
        String html = service.toHtml("- [ ] Включены только TLS 1.2\n- [x] Отключены SSLv3");

        assertThat(html).contains("class=\"task-list-item\"");
        assertThat(html).contains("type=\"checkbox\"");
        assertThat(html).contains("checked");
        assertThat(html).contains("disabled");
        assertThat(html).doesNotContain("[ ]");
        assertThat(html).doesNotContain("[x]");
    }

    @Test
    void givesTaskListCheckboxesAccessibleNameFromState() {
        // Безымянный disabled-checkbox скринридер объявляет как «флажок» без
        // состояния — то есть единственное, что этот элемент несёт (отмечен пункт
        // или нет), до пользователя не доходит. Имя — только состояние: текст
        // пункта лежит рядом в том же <li> и будет прочитан следом.
        String html = service.toHtml("- [ ] Не сделано\n- [x] Сделано");

        assertThat(html).contains("aria-label=\"не выполнено\"");
        assertThat(html).contains("aria-label=\"выполнено\"");
    }

    @Test
    void shiftsHeadingsSoFragmentStartsAtH2() {
        // Фрагмент встраивается под h1 страницы (сам вопрос). Автор markdown про
        // это не знает и начинает с ###, давая разрыв h1 → h3 (WCAG 1.3.1).
        // Лестница сдвигается целиком, относительная вложенность сохраняется.
        String html = service.toHtml("### Форматы\n\nтекст\n\n#### Детали\n\nтекст");

        assertThat(html).contains("<h2>Форматы</h2>");
        assertThat(html).contains("<h3>Детали</h3>");
        assertThat(html).doesNotContain("<h4>");
    }

    @Test
    void keepsHeadingsWhenFragmentAlreadyStartsAtH2() {
        String html = service.toHtml("## Раздел\n\n### Подраздел");

        assertThat(html).contains("<h2>Раздел</h2>");
        assertThat(html).contains("<h3>Подраздел</h3>");
    }

    @Test
    void clampsDeepHeadingsAtH6() {
        // h7 не существует: при сдвиге вниз уровни глубже h6 схлопываются в h6,
        // иначе получился бы несуществующий тег и потерянная семантика.
        String html = service.toHtml("# Верх\n\n###### Глубоко");

        assertThat(html).contains("<h2>Верх</h2>");
        assertThat(html).contains("<h6>Глубоко</h6>");
        assertThat(html).doesNotContain("<h7>");
    }

    @Test
    void stripsNonCheckboxInputInjectedInMarkdown() {
        // Safelist пропускает <input> ради task-list, но defense-in-depth срезает
        // любой input с type!=checkbox (text/hidden/…).
        String html = service.toHtml("Текст <input type=\"text\" name=\"x\"> и <input type=\"hidden\" value=\"y\">.");

        assertThat(html).doesNotContain("type=\"text\"");
        assertThat(html).doesNotContain("type=\"hidden\"");
        assertThat(html).doesNotContain("name=\"x\"");
    }

    @Test
    void rendersGfmTableAsHtmlTable() {
        // Регрессия: без TablesExtension flexmark схлопывал строки таблицы в <p>,
        // и пользователь видел сырой pipe-текст в пояснениях/чек-листах.
        String md = "| Вопрос | Зачем |\n|--------|-------|\n| Размер входа? | Сложность |\n";
        String html = service.toHtml(md);

        assertThat(html).contains("<table");
        assertThat(html).contains("<th>Вопрос</th>");
        assertThat(html).contains("<td>Размер входа?</td>");
        assertThat(html).doesNotContain("| Вопрос | Зачем |");
    }

    @Test
    void wrapsProseTableIntoScrollContainerAndGivesItComponentClasses() {
        // Ширину таблицы задаёт автор шпаргалки, а не мы: пять колонок с кодом не
        // сожмутся до полосы чтения ни при каком переносе. Раньше это лечилось
        // `display:block` на самой таблице — приём создаёт внутри анонимный табличный
        // бокс по содержимому, и на коротком контенте справа оставалась мёртвая полоса
        // (замер: 377px из 600px). Скроллит обёртка, таблица остаётся таблицей.
        String html = service.toHtml("| A | B |\n|---|---|\n| 1 | 2 |\n");

        assertThat(html).contains("<div class=\"table-scroll\">");
        assertThat(html).contains("class=\"data-table is-ruled\"");
        assertThat(html)
                .as("скролл принадлежит обёртке — таблица не должна становиться блоком")
                .doesNotContain("display:block");
    }

    @Test
    void doesNotDoubleWrapTableAlreadyInsideScrollContainer() {
        // Обёртка в исходнике шпаргалки (или повторный прогон постобработки) не должна
        // давать вложенные скролл-контейнеры: два вложенных overflow — два тап-стопа и
        // непредсказуемый замер переполнения.
        String html = service.toHtml("<div class=\"table-scroll\"><table><tr><td>1</td></tr></table></div>");

        assertThat(html.split("table-scroll", -1)).hasSize(2);
    }

    @Test
    void stripsUnsafeAnchorHrefs() {
        String html = service.toHtml(
                "click [x](javascript:alert(1)) and [y](/path) and [z](https://example.com) and [w](data:text/html,hi)");

        assertThat(html).contains("<a");
        assertThat(html).doesNotContain("javascript:");
        assertThat(html).doesNotContain("data:");
        assertThat(html).contains("href=\"/path\"");
        assertThat(html).contains("href=\"https://example.com\"");
    }

    @Test
    void returnsEmptyOnNullOrBlankInput() {
        assertThat(service.toHtml(null)).isEmpty();
        assertThat(service.toHtml("")).isEmpty();
        assertThat(service.toHtml("   ")).isEmpty();
    }

    @Test
    void extractsPlainTextWithoutMarkdown() {
        String text = service.toPlainText("**bold** _it_ `code` [link](http://x)");

        assertThat(text).isEqualTo("bold it code link");
    }

    @Test
    void inlineHtmlRendersInlineCodeWithoutParagraphWrapper() {
        // Регрессия: текст варианта рендерился th:text → пользователь видел литералы
        // `HashMap` с бэктиками. toInlineHtml даёт <code>, и БЕЗ блочного <p>, чтобы
        // не ломать инлайн-раскладку label (бейдж + текст в одну строку).
        String html = service.toInlineHtml("Использовать `HashMap` для O(1)");

        assertThat(html).contains("<code>HashMap</code>");
        assertThat(html).doesNotContain("`");
        assertThat(html).doesNotStartWith("<p>");
        assertThat(html).doesNotContain("</p>");
    }

    @Test
    void inlineHtmlRendersBoldAndItalicInline() {
        String html = service.toInlineHtml("**важно** и *тонко*");

        assertThat(html).contains("<strong>важно</strong>");
        assertThat(html).contains("<em>тонко</em>");
        assertThat(html).doesNotContain("<p>");
    }

    @Test
    void inlineHtmlLeavesPlainTextUntouched() {
        String html = service.toInlineHtml("Просто текст без разметки");

        assertThat(html).isEqualTo("Просто текст без разметки");
    }

    @Test
    void inlineHtmlStripsDangerousTags() {
        String html = service.toInlineHtml("ok <script>alert(1)</script> `code`");

        assertThat(html).doesNotContain("<script");
        assertThat(html).doesNotContain("alert(1)");
        assertThat(html).contains("<code>code</code>");
    }

    @Test
    void inlineHtmlReturnsEmptyOnNullOrBlank() {
        assertThat(service.toInlineHtml(null)).isEmpty();
        assertThat(service.toInlineHtml("")).isEmpty();
        assertThat(service.toInlineHtml("   ")).isEmpty();
    }

    @Test
    void inlineHtmlStripsJavascriptLinks() {
        // Узкий INLINE_SAFELIST не разрешает <a> вовсе → javascript:-href невозможен,
        // остаётся только текст метки.
        String html = service.toInlineHtml("жми [сюда](javascript:alert(document.cookie))");

        assertThat(html).doesNotContain("javascript");
        assertThat(html).doesNotContain("<a");
        assertThat(html).contains("сюда");
    }

    @Test
    void inlineHtmlStripsImageWithEventHandler() {
        // raw inline HTML с on*-обработчиком должен быть вычищен (атрибуты не разрешены,
        // тег <img> не в allow-list).
        String html = service.toInlineHtml("текст <img src=x onerror=alert(1)> ещё");

        assertThat(html).doesNotContain("<img");
        assertThat(html).doesNotContain("onerror");
        assertThat(html).doesNotContain("alert(1)");
    }

    @Test
    void stripsScriptTagsEmbeddedInMermaidFence() {
        String html = service.toHtml("```mermaid\ngraph TD;\nA-->B;\n<script>alert(1)</script>\n```");

        assertThat(html).contains("<div class=\"mermaid\">");
        assertThat(html).doesNotContain("<script");
        assertThat(html).doesNotContain("alert(1)");
    }

    @Test
    void stripsJavascriptProtocolInMarkdownLinkNearMermaid() {
        String md = "Before [x](javascript:alert(1)).\n\n```mermaid\nflowchart LR\n  A --> B\n```\n\nAfter.";
        String html = service.toHtml(md);

        assertThat(html).doesNotContain("javascript:");
        assertThat(html).contains("<div class=\"mermaid\">");
        assertThat(html).contains("Before");
        assertThat(html).contains("After");
    }

    @Test
    void stripsDataUriInMarkdownLinkNearMermaid() {
        String md = "See [payload](data:text/html,<script>alert(1)</script>).\n\n```mermaid\npie title T\n  \"A\" : 1\n```";
        String html = service.toHtml(md);

        assertThat(html).doesNotContain("data:");
        assertThat(html).contains("<div class=\"mermaid\">");
    }

    @Test
    void stripsProtocolRelativeMarkdownLinks() {
        String html = service.toHtml("Go [elsewhere](//evil.example/phish).");

        assertThat(html).doesNotContain("//evil.example");
        assertThat(html).doesNotContain("href=\"//");
        assertThat(html).contains("elsewhere");
    }

    @Test
    void inlineHtmlStripsLanguageClassButKeepsCode() {
        // INLINE_SAFELIST не разрешает атрибуты — class на <code> отбрасывается,
        // но сам инлайн-код сохраняется.
        String html = service.toInlineHtml("`x`");

        assertThat(html).isEqualTo("<code>x</code>");
    }

    @Test
    void allowsSafeSvgAndStripsScriptInsideSvg() {
        String html = service.toHtml(
                "Icon <svg viewBox=\"0 0 10 10\"><path d=\"M0 0h10v10H0z\"/><script>alert(1)</script></svg>");

        assertThat(html).contains("<svg");
        assertThat(html).contains("<path");
        assertThat(html).doesNotContain("<script");
        assertThat(html).doesNotContain("alert(1)");
    }

    @Test
    void stripsExternalUseHrefOnSvg() {
        String html = service.toHtml(
                "<svg><use href=\"https://evil.example/x.svg#i\"></use></svg>");

        assertThat(html).doesNotContain("https://evil.example");
    }

    @Test
    void stripsUrlEncodedJavascriptHref() {
        // %73 = 's'; isSafeHref декодирует href перед проверкой, поэтому
        // обфускация процент-кодированием не обходит запрет javascript:.
        String html = service.toHtml("жми [x](java%73cript:alert(1))");

        assertThat(html).doesNotContain("javascript");
        assertThat(html).doesNotContain("%73cript");
        assertThat(html).contains("<a"); // сам якорь остаётся, но без href
    }

    @Test
    void stripsHrefWithMalformedPercentEncoding() {
        // URLDecoder бросает IllegalArgumentException на битом %-encoding →
        // isSafeHref возвращает false (fail-closed), href удаляется.
        String html = service.toHtml("ссылка [x](%zz)");

        assertThat(html).doesNotContain("href=\"%zz\"");
    }

    @Test
    void stripsVbscriptHref() {
        String html = service.toHtml("[x](vbscript:msgbox(1))");

        assertThat(html).doesNotContain("vbscript");
    }

    @Test
    void preservesMailtoHref() {
        String html = service.toHtml("напиши [нам](mailto:team@example.com)");

        assertThat(html).contains("href=\"mailto:team@example.com\"");
    }

    @Test
    void preservesSameDocumentFragmentHref() {
        String html = service.toHtml("к [разделу](#section-2)");

        assertThat(html).contains("href=\"#section-2\"");
    }

    @Test
    void routesWikiLinksToTheRequestedSection() {
        var links = Jsoup.parseBodyFragment(service.toHtml(
                "[[demo#Q7]] [[demo#Q7|Правило]] [[demo#Q999]] [[demo]] [[dir/name&extra#Q7]]")).select("a");
        assertThat(links.eachAttr("href")).containsExactly("/theory?topic=demo&section=Q7",
                "/theory?topic=demo&section=Q7", "/theory?topic=demo&section=Q999",
                "/theory?topic=demo", "/theory?topic=dir%2Fname%26extra&section=Q7");
        assertThat(links.eachText()).startsWith("demo#Q7", "Правило");
        assertThat(links).allMatch(a -> a.attr("target").equals("_blank") && a.attr("rel").contains("noopener"));
    }

    @Test
    void plainTextPreviewReturnsShortTextUnchanged() {
        // Длина <= maxLength — без обрезки и без «…». Overload без maxLength
        // использует app.search.preview-max-length (=200 в setUp).
        assertThat(service.toPlainTextPreview("короткий текст", 200)).isEqualTo("короткий текст");
        assertThat(service.toPlainTextPreview("короткий текст")).isEqualTo("короткий текст");
    }

    @Test
    void plainTextPreviewTruncatesAtWordBoundaryWithEllipsis() {
        // maxLength=10: последний пробел на позиции 7 (>= maxLength/2) → режем по слову.
        String preview = service.toPlainTextPreview("one two three four five six", 10);

        assertThat(preview).isEqualTo("one two…");
    }

    @Test
    void plainTextPreviewHardCutsWhenNoEarlyWordBoundary() {
        // Первое слово длиннее maxLength: пробел (поз. 16) слишком поздно
        // (cut < maxLength/2) → жёсткая обрезка ровно по maxLength=10.
        String preview = service.toPlainTextPreview("abcdefghijklmnop qrst", 10);

        assertThat(preview).isEqualTo("abcdefghij…");
    }
}
