package dev.tamboui.reveal.markdown;

import java.util.List;

public record DeckSection(int index, List<Slide> slides) {
    public Slide slideAt(int v) {
        return slides.get(v);
    }

    public int size() {
        return slides.size();
    }
}
