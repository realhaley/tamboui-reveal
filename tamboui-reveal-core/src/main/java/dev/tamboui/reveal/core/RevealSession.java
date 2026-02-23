package dev.tamboui.reveal.core;

import dev.tamboui.reveal.markdown.SlideDeck;

public class RevealSession {
    private final SlideDeck deck;
    private int currentIndex;

    public RevealSession(SlideDeck deck) {
        this.deck = deck;
        this.currentIndex = 0;
    }

    public int currentIndex() {
        return currentIndex;
    }

    public int totalSlides() {
        return deck.size();
    }

    public void next() {
        if (currentIndex < deck.size() - 1) {
            currentIndex++;
        }
    }

    public void previous() {
        if (currentIndex > 0) {
            currentIndex--;
        }
    }
}
