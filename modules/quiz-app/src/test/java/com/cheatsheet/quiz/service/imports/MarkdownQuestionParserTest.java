package com.cheatsheet.quiz.service.imports;

import com.cheatsheet.quiz.config.app.AppProperties;
import com.cheatsheet.quiz.domain.QuestionType;
import com.cheatsheet.quiz.service.diagram.DiagramPaletteNormalizer;
import com.cheatsheet.quiz.infrastructure.render.MarkdownRenderService;
import org.jsoup.Jsoup;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class MarkdownQuestionParserTest {

    @TempDir
    Path tempDir;

    private MarkdownQuestionParser parser() {
        AppProperties properties = new AppProperties();
        AppProperties.Import importSettings = new AppProperties.Import();
        importSettings.setMinCodeBlockLength(20);
        properties.setImportSettings(importSettings);
        return new MarkdownQuestionParser(properties, new DiagramPaletteNormalizer());
    }

    /** Парсер с дефолтными настройками импорта — для проверок разбора заголовков. */
    private MarkdownQuestionParser defaultParser() {
        return new MarkdownQuestionParser(new AppProperties(), new DiagramPaletteNormalizer());
    }

    private static final String THEORY = """

            ```python
            print("SOLUTION: a long listing from the theory must remain hidden")
            ```
            ```mermaid
            graph LR; A-->SOLUTION
            ```
            """;

    @Test
    void unmarkedQuestionKeepsDefaultThresholdAndFirstDiagram() throws IOException {
        Path file = tempDir.resolve("legacy.md");
        Files.writeString(file, "## Q1. Пример\n```python\nprint(2 + 2)\n```\n" + THEORY);
        var parsed = defaultParser().parse(file).get(0);
        assertThat(parsed.codeSnippet()).startsWith("print(\"SOLUTION:");
        assertThat(parsed.diagramMermaid()).contains("A-->SOLUTION");
        assertThat(new MarkdownRenderService(new AppProperties()).quizInputTable(parsed.answerMarkdown())).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"> [!quiz-input]", "> [!quiz-input", "> [!quiz-input] extra",
            "> [!quiz-input]\n> ```python\n> print(1)", "> [!quiz-input]\n> | incomplete |",
            "> [!quiz-input]\n> ```\n> ok\n> ```\n> unexpected"})
    void brokenInputNeverFallsBackToTheory(String input) throws IOException {
        Path file = tempDir.resolve("broken.md");
        Files.writeString(file, "## Q1. Что получится?\n" + input + THEORY);
        var parsed = defaultParser().parse(file).get(0);
        assertThat(parsed.codeSnippet()).isNull();
        assertThat(parsed.diagramMermaid()).isNull();
        assertThat(parsed.questionType()).isEqualTo(QuestionType.TEXT);
        var renderer = new MarkdownRenderService(new AppProperties());
        assertThat(renderer.quizInputTable(parsed.answerMarkdown())).isEmpty();
        assertThat(renderer.toHtml(parsed.answerMarkdown())).contains("SOLUTION").doesNotContain("quiz-input");
    }

    @Test
    void tableAloneDoesNotPullInCodeOrMermaidAndIsSanitized() throws IOException {
        Path file = tempDir.resolve("table.md");
        Files.writeString(file, """
                ## Q1. Какое значение?
                > [!quiz-input]
                > | Заголовок | Число |
                > | --- | --- |
                > | <script>alert(1)</script>А | 12 |
                """ + THEORY);
        var parsed = defaultParser().parse(file).get(0);
        assertThat(parsed.codeSnippet()).isNull();
        assertThat(parsed.diagramMermaid()).isNull();
        var renderer = new MarkdownRenderService(new AppProperties());
        String table = renderer.quizInputTable(parsed.answerMarkdown());
        assertThat(table).doesNotContain("SOLUTION", "script", "alert", "quiz-input");
        assertThat(Jsoup.parse(table).select("td").eachText()).containsExactly("А", "12");
        assertThat(renderer.toPlainText(parsed.answerMarkdown())).doesNotContain("quiz-input");
    }

    @Test
    void shortInputKeepsIndentationAndDoesNotAbsorbUnquotedLines() throws IOException {
        Path file = tempDir.resolve("code.md");
        String code = "    emit(1 < 2, 'A & B', [[0]])";
        Files.writeString(file, "## Q1. Что выведет код?\n> [!quiz-input]\n> ~~~python\n> " + code
                + "\n> ~~~\nТеория" + THEORY);
        var parsed = defaultParser().parse(file).get(0);
        assertThat(parsed.codeSnippet()).isEqualTo(code);
        assertThat(parsed.diagramMermaid()).isNull();
        var renderer = new MarkdownRenderService(new AppProperties());
        var html = Jsoup.parse(renderer.toHtml(parsed.answerMarkdown()));
        assertThat(html.expectFirst("pre code").wholeText()).isEqualTo(code + "\n");
        assertThat(html.text()).contains("Теория", "SOLUTION").doesNotContain("quiz-input");
    }

    @ParameterizedTest
    @ValueSource(strings = {"python", "python3", "c++ linenums"})
    void preservesListingBeforeAndAfterAnswer(String info) throws IOException {
        String code = "    if left < right and ready:\n\t\temit(\"A & B\", [[0]])\n\n    finish()  ";
        Path file = tempDir.resolve("listing.md");
        Files.writeString(file, "## Q1. Что выведет код?\n```" + info + "\n" + code + "\n```");

        var question = parser().parse(file).get(0);
        assertThat(question.codeSnippet()).isEqualTo(code);
        var renderer = new MarkdownRenderService(new AppProperties());
        var answer = Jsoup.parseBodyFragment(renderer.toHtml(question.answerMarkdown()));
        assertThat(answer.expectFirst("pre > code").wholeText()).isEqualTo(code + "\n");
    }

    @ParameterizedTest
    @ValueSource(strings = {"````", "~~~"})
    void keepsNestedMarkdownInOneQuestion(String fence) throws IOException {
        String code = "```text\n## Q99. Заголовок внутри примера\n```";
        Path file = tempDir.resolve("nested.md");
        Files.writeString(file, "## Q1. Формат\n" + fence + "markdown\n" + code + "\n" + fence + "\n## Q2. Далее");

        var questions = parser().parse(file);
        assertThat(questions).hasSize(2);
        assertThat(questions.get(0).codeSnippet()).isEqualTo(code);
        assertThat(questions.get(1).questionNumber()).isEqualTo("2");
    }

    @Test
    void ignoresPaddingWhenSelectingFirstLongEnoughListing() throws IOException {
        Path file = tempDir.resolve("short.md");
        String code = "    print('this is long enough')";
        Files.writeString(file, "## Q1. Пример\n```python\n                    pass\n```\n\n```python\n"
                + code + "\n```");

        assertThat(parser().parse(file).get(0).codeSnippet()).isEqualTo(code);
    }

    @Test
    void parsesImportantQuestionAndDetectsCodeSnippet() throws IOException {
        Path file = tempDir.resolve("questions.md");
        Files.writeString(file, """
                ## Q1. Что такое DI? (!)
                DI — это внедрение зависимостей.

                ## Q2 Что выведет код?
                ```java
                public class Demo {
                    public static void main(String[] args) {
                        for (int i = 0; i < 10; i++) {
                            System.out.println(i);
                        }
                    }
                }
                ```
                """);

        List<MarkdownQuestionParser.ParsedQuestion> questions = parser().parse(file);

        assertThat(questions).hasSize(2);
        assertThat(questions.get(0).important()).isTrue();
        assertThat(questions.get(0).questionText()).doesNotContain("(!)");
        assertThat(questions.get(1).questionType()).isEqualTo(QuestionType.CODE);
        assertThat(questions.get(1).codeSnippet()).contains("for (int i = 0; i < 10; i++)");
    }

    @Test
    void routesMermaidFenceToDiagramNotCodeSnippet() throws IOException {
        Path file = tempDir.resolve("mermaid.md");
        Files.writeString(file, """
                ## Q1. Как устроены ACID-свойства транзакции?
                Транзакция обладает свойствами ACID.

                ```mermaid
                graph LR
                    A[Atomicity] --> C[Consistency]
                    C --> I[Isolation]
                    I --> D[Durability]
                ```
                """);

        List<MarkdownQuestionParser.ParsedQuestion> questions = parser().parse(file);

        assertThat(questions).hasSize(1);
        MarkdownQuestionParser.ParsedQuestion q = questions.get(0);
        // mermaid-блок — диаграмма, не код: тело идёт в diagramMermaid, а не в codeSnippet.
        assertThat(q.questionType()).isEqualTo(QuestionType.TEXT);
        assertThat(q.codeSnippet()).isNull();
        assertThat(q.diagramMermaid()).contains("graph LR").contains("Atomicity");
    }

    @Test
    void extractsBothMermaidDiagramAndCodeSnippet() throws IOException {
        Path file = tempDir.resolve("mixed.md");
        Files.writeString(file, """
                ## Q1. Что выведет код и как устроен поток?
                Разбор ниже.

                ```mermaid
                graph TD
                    Start --> Finish
                ```

                ```java
                for (int i = 0; i < 10; i++) {
                    System.out.println(i);
                }
                ```
                """);

        List<MarkdownQuestionParser.ParsedQuestion> questions = parser().parse(file);

        assertThat(questions).hasSize(1);
        MarkdownQuestionParser.ParsedQuestion q = questions.get(0);
        // Оба блока извлекаются независимо: mermaid → диаграмма, java → код.
        assertThat(q.diagramMermaid()).contains("graph TD");
        assertThat(q.questionType()).isEqualTo(QuestionType.CODE);
        assertThat(q.codeSnippet()).contains("for (int i = 0; i < 10; i++)").doesNotContain("graph TD");
    }

    @Test
    void doesNotSplitOnQuestionHeaderInsideCodeFence() throws IOException {
        // Строка "## Q99 ..." внутри fenced-блока — это контент примера, а не новый
        // вопрос. До fence-aware разбора парсер резал ответ здесь и порождал спурьёзный
        // вопрос (2 вместо 1). Проверяем, что заголовок-в-блоке остаётся телом ответа.
        Path file = tempDir.resolve("nested-header.md");
        Files.writeString(file, """
                ## Q1. Как выглядит формат вопроса?
                Пример разметки вопроса ниже.

                ```markdown
                ## Q99 Пример заголовка внутри блока кода
                Это тело примера, не настоящий вопрос.
                ```
                """);

        List<MarkdownQuestionParser.ParsedQuestion> questions = parser().parse(file);

        assertThat(questions).hasSize(1);
        assertThat(questions.get(0).questionNumber()).isEqualTo("1");
        // Заголовок-в-блоке не отделился — он часть ответа первого вопроса.
        assertThat(questions.get(0).answerMarkdown()).contains("## Q99");
    }

    @Test
    void parsesMarkdownWithoutMcqBlocks() throws IOException {
        Path file = tempDir.resolve("clean.md");
        Files.writeString(file, """
                ## Q1. (!) What is X?

                X is a thing that does Y.

                ## Q2. Why use Z?

                Z is useful because of W.
                """);

        List<MarkdownQuestionParser.ParsedQuestion> questions = parser().parse(file);

        assertThat(questions).hasSize(2);
        assertThat(questions.get(0).important()).isTrue();
        assertThat(questions.get(0).answerMarkdown()).contains("X is a thing");
        assertThat(questions.get(1).important()).isFalse();
    }

    /**
     * Захардкоженные в markdown цвета не доходят до базы: их место занимают
     * семантические классы, которые фронтенд красит токенами текущей темы.
     */
    @Test
    void normalizesHardcodedDiagramColorsToSemanticClasses() throws IOException {
        Path file = tempDir.resolve("colored-diagram.md");
        Files.writeString(file, """
                ## Q1. Что происходит при ошибке?
                Разбор ниже.

                ```mermaid
                graph TD
                    OK[Успех] --> FAIL[Ошибка]
                    style OK fill:#4caf50,color:#fff
                    style FAIL fill:#ff6b6b,color:#fff
                ```
                """);

        MarkdownQuestionParser.ParsedQuestion q = parser().parse(file).get(0);

        assertThat(q.diagramMermaid())
                .doesNotContain("#4caf50", "#ff6b6b")
                .contains("class OK dgmSuccess")
                .contains("class FAIL dgmDanger");
    }

    @Test
    void parsesQuestionsWithNewImportantMarker() throws IOException {
        Path file = tempDir.resolve("interview.md");
        Files.writeString(file, """
                # Заголовок

                ## Полезные ссылки

                ## Q1. (!) Что такое тест?

                Это ответ на первый вопрос.

                ## Q2. Второй вопрос?

                Второй ответ.
                """);

        List<MarkdownQuestionParser.ParsedQuestion> questions = defaultParser().parse(file);

        assertThat(questions).hasSize(2);
        assertThat(questions.get(0).questionText()).isEqualTo("Что такое тест?");
        assertThat(questions.get(0).important()).isTrue();
        assertThat(questions.get(0).answerMarkdown()).contains("Это ответ");
        assertThat(questions.get(1).questionText()).isEqualTo("Второй вопрос?");
        assertThat(questions.get(1).important()).isFalse();
    }

    @Test
    void parsesQuestionsWithLegacyImportantMarker() throws IOException {
        Path file = tempDir.resolve("legacy.md");
        Files.writeString(file, """
                ## Q1. (ВАЖНО) Что такое legacy?

                Ответ про legacy маркер.
                """);

        List<MarkdownQuestionParser.ParsedQuestion> questions = defaultParser().parse(file);

        assertThat(questions).hasSize(1);
        assertThat(questions.get(0).questionText()).isEqualTo("Что такое legacy?");
        assertThat(questions.get(0).important()).isTrue();
    }

    @Test
    void parsesQuestionsWithoutDotAfterNumber() throws IOException {
        Path file = tempDir.resolve("no-dot.md");
        Files.writeString(file, """
                ## Q1 Первый вопрос без точки?

                Ответ 1.

                ## Q2 Второй вопрос без точки?

                Ответ 2.
                """);

        List<MarkdownQuestionParser.ParsedQuestion> questions = defaultParser().parse(file);

        assertThat(questions).hasSize(2);
        assertThat(questions.get(0).questionText()).isEqualTo("Первый вопрос без точки?");
        assertThat(questions.get(1).questionText()).isEqualTo("Второй вопрос без точки?");
    }

    /** Заголовок без «?» остаётся как есть — вопросы бывают в форме «Объясни…». */
    @Test
    void keepsQuestionTextWithoutQuestionMark() throws IOException {
        Path file = tempDir.resolve("normalize-question.md");
        Files.writeString(file, """
                ## Q1. Объясни принцип Dependency Injection

                Ответ.
                """);

        List<MarkdownQuestionParser.ParsedQuestion> questions = defaultParser().parse(file);

        assertThat(questions).hasSize(1);
        assertThat(questions.get(0).questionText()).isEqualTo("Объясни принцип Dependency Injection");
    }

    /**
     * Соседние заголовки нормализуются независимо: у одного «?» нет и не появляется,
     * у другого он есть и не пропадает. Проверять надо именно парой — на одиночном
     * заголовке правило «не трогать пунктуацию» неотличимо от правила «срезать
     * последний символ», а разъезжается оно только когда в файле оба случая сразу.
     */
    @Test
    void normalizesAdjacentQuestionsIndependentlyOfQuestionMark() throws IOException {
        Path file = tempDir.resolve("ambiguous-normalize.md");
        Files.writeString(file, """
                ## Q1. Какие есть типы изоляции транзакций

                Ответ.

                ## Q2. Что лучше использовать JOIN или подзапросы?

                Ответ 2.
                """);

        List<MarkdownQuestionParser.ParsedQuestion> questions = defaultParser().parse(file);

        assertThat(questions).hasSize(2);
        assertThat(questions.get(0).questionText()).isEqualTo("Какие есть типы изоляции транзакций");
        assertThat(questions.get(1).questionText()).isEqualTo("Что лучше использовать JOIN или подзапросы?");
    }
}
