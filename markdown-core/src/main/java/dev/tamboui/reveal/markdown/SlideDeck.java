package dev.tamboui.reveal.markdown;

import java.util.List;

public record SlideDeck(List<Slide> slides) {
    public int size() {
        return slides.size();
    }
}
