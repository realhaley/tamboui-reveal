package dev.tamboui.reveal.markdown;

import java.util.List;

public record SlideDeck(List<DeckSection> sections) {
    public int horizontalSize() {
        return sections.size();
    }

    public DeckSection section(int h) {
        return sections.get(h);
    }

    public int totalSlides() {
        return sections.stream().mapToInt(DeckSection::size).sum();
    }
}
