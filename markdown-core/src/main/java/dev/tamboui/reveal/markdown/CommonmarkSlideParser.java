package dev.tamboui.reveal.markdown;

import java.util.ArrayList;
import java.util.List;

import org.commonmark.node.Node;
import org.commonmark.parser.Parser;

/**
 * Reveal-style parser.
 *
 * Horizontal delimiter: `---`
 * Vertical delimiter: `--`
 */
public class CommonmarkSlideParser {

    private final Parser parser = Parser.builder().build();

    public SlideDeck parse(String markdown) {
        Node ignoredAst = parser.parse(markdown == null ? "" : markdown);
        if (ignoredAst == null) {
            return new SlideDeck(List.of());
        }

        String[] horizontal = (markdown == null ? "" : markdown).split("(?m)^---\\s*$");
        List<DeckSection> sections = new ArrayList<>();

        for (int h = 0; h < horizontal.length; h++) {
            String hs = horizontal[h].trim();
            if (hs.isEmpty()) {
                continue;
            }
            String[] vertical = hs.split("(?m)^--\\s*$");
            List<Slide> slides = new ArrayList<>();
            for (String vs : vertical) {
                String trimmed = vs.trim();
                if (!trimmed.isEmpty()) {
                    slides.add(new Slide(trimmed, slides.size()));
                }
            }
            if (!slides.isEmpty()) {
                sections.add(new DeckSection(sections.size(), slides));
            }
        }
        return new SlideDeck(sections);
    }
}
