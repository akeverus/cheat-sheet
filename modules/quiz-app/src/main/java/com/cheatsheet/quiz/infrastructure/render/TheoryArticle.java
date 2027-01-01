package com.cheatsheet.quiz.infrastructure.render;

import java.util.ArrayList;
import java.util.List;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;

/** Оглавление строится по очищенному тексту. У повторяющихся подзаголовков разные якоря. */
public record TheoryArticle(String html, List<Part> parts, boolean hasCode, boolean hasTables) {
    public record Part(String id, String title) {}

    static TheoryArticle from(Document doc) {
        var code = doc.select("pre:not(.mermaid)");
        var tables = doc.select(".table-scroll");
        for (int i = 0; i < code.size(); i++) {
            labelScrollArea(code.get(i), "Листинг " + (i + 1));
        }
        for (int i = 0; i < tables.size(); i++) {
            labelScrollArea(tables.get(i), "Таблица " + (i + 1));
        }

        var parts = new ArrayList<Part>();
        for (Element block : doc.body().children()) {
            String title = partTitle(block);
            if (!title.isBlank()) {
                String id = "reading-part-" + (parts.size() + 1);
                block.attr("id", id);
                if (!block.hasAttr("tabindex")) {
                    block.attr("tabindex", "-1");
                }
                parts.add(new Part(id, title));
            }
        }
        return new TheoryArticle(doc.body().html(), List.copyOf(parts), !code.isEmpty(), !tables.isEmpty());
    }

    private static void labelScrollArea(Element block, String label) {
        block.attr("tabindex", "0").attr("role", "region").attr("aria-label", label)
                .attr("data-scroll-label", label);
    }

    private static String partTitle(Element block) {
        if (block.hasAttr("data-scroll-label")) {
            return block.attr("data-scroll-label");
        }
        if (block.is("h2,h3,h4,h5,h6")) {
            return block.text();
        }
        // В шпаргалках заголовок часто набран жирным в начале абзаца.
        if (block.normalName().equals("p") && block.firstElementChild() != null) {
            var lead = block.firstElementChild();
            if (lead.normalName().equals("strong") && block.firstChild() == lead) {
                String title = lead.text();
                if (title.equals(block.text()) || title.endsWith(":") || title.endsWith(".")) {
                    return title;
                }
            }
        }
        return "";
    }
}
