package dev.tamboui.reveal.markdown;

import java.util.ArrayList;
import java.util.List;

import org.commonmark.node.Node;
import org.commonmark.parser.Parser;

/**
 * Reveal-style split parser using `---` as horizontal delimiter.
 * Uses CommonMark parser to validate input and keep a path for AST use later.
 */
public class CommonmarkSlideParser {

    private final Parser parser = Parser.builder().build();

    public SlideDeck parse(String markdown) {
        Node ignoredAst = parser.parse(markdown == null ? "" : markdown);
        if (ignoredAst == null) {
            return new SlideDeck(List.of());
        }

        String[] parts = (markdown == null ? "" : markdown)
                .split("(?m)^---\\s*$");
        List<Slide> slides = new ArrayList<>();
        for (int i = 0; i < parts.length; i++) {
            String trimmed = parts[i].trim();
            if (!trimmed.isEmpty()) {
                slides.add(new Slide(trimmed, slides.size()));
            }
        }
        return new SlideDeck(slides);
    }
}
