package com.cheatsheet.quiz.common.util;

import com.vladsch.flexmark.ast.FencedCodeBlock;
import com.vladsch.flexmark.ext.tables.TableBlock;
import com.vladsch.flexmark.ext.tables.TablesExtension;
import com.vladsch.flexmark.parser.Parser;
import com.vladsch.flexmark.util.ast.Node;
import com.vladsch.flexmark.util.misc.CharPredicate;
import org.apache.commons.lang3.StringUtils;

import java.util.List;
import java.util.Optional;
import java.util.regex.Pattern;

/**
 * Явная вводная в начале ответа. Отсутствие маркера допускает прежний поиск примеров.
 * Повреждённая вводная даёт пустой материал, чтобы не подставить решение из теории.
 */
public record QuizInput(String code, String tableMarkdown, String answer) {
    private static final Pattern HEADER = Pattern.compile("^(?:>\\h*)?\\[!quiz-input\\b", Pattern.CASE_INSENSITIVE);
    private static final Parser PARSER = Parser.builder().extensions(List.of(TablesExtension.create())).build();

    public static Optional<QuizInput> parse(String markdown) {
        if (markdown == null || markdown.isBlank()) {
            return Optional.empty();
        }
        String source = markdown.stripLeading();
        if (!HEADER.matcher(source).lookingAt()) {
            return Optional.empty();
        }
        // Нестрогое продолжение цитаты в Markdown может захватить соседние строки решения.
        // Только явный знак > на каждой строке разрешает её показ до выбора.
        List<String> lines = source.lines().toList();
        String header = lines.get(0).stripTrailing();
        var body = new StringBuilder();
        int end = 1;
        while (end < lines.size() && lines.get(end).startsWith(">")) {
            String line = lines.get(end++);
            body.append(line.substring(line.startsWith("> ") ? 2 : 1)).append('\n');
        }
        String remainder = String.join("\n", lines.subList(end, lines.size()));
        QuizInput invalid = new QuizInput(null, null, String.join("\n", lines.subList(1, lines.size())));
        if (!header.matches(">\\h*\\[!quiz-input]")) {
            return Optional.of(invalid);
        }
        String code = null;
        String table = null;
        for (Node node : PARSER.parse(body.toString()).getChildren()) {
            if (node instanceof FencedCodeBlock block && code == null && !block.getClosingMarker().isEmpty()
                    && !"mermaid".equalsIgnoreCase(block.getInfoDelimitedByAny(CharPredicate.SPACE_TAB).toString())) {
                code = StringUtils.chomp(block.getContentChars().toString());
                if (code.isBlank()) {
                    return Optional.of(invalid);
                }
            } else if (node instanceof TableBlock && table == null) {
                table = node.getChars().toString();
            } else {
                return Optional.of(invalid);
            }
        }
        return Optional.of(new QuizInput(code, table, body + "\n" + remainder));
    }
}
