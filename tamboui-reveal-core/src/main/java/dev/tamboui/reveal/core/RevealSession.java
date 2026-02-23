package dev.tamboui.reveal.core;

import dev.tamboui.reveal.markdown.DeckPosition;
import dev.tamboui.reveal.markdown.DeckSection;
import dev.tamboui.reveal.markdown.Slide;
import dev.tamboui.reveal.markdown.SlideDeck;

public class RevealSession {
    private final SlideDeck deck;
    private int h;
    private int v;

    public RevealSession(SlideDeck deck) {
        this.deck = deck;
        this.h = 0;
        this.v = 0;
    }

    public DeckPosition position() {
        return new DeckPosition(h, v);
    }

    public int totalSlides() {
        return deck.totalSlides();
    }

    public Slide currentSlide() {
        return currentSection().slideAt(v);
    }

    public boolean move(Direction direction) {
        return switch (direction) {
            case RIGHT -> moveRight();
            case LEFT -> moveLeft();
            case DOWN -> moveDown();
            case UP -> moveUp();
        };
    }

    private DeckSection currentSection() {
        return deck.section(h);
    }

    private boolean moveRight() {
        if (h + 1 < deck.horizontalSize()) {
            h++;
            v = 0;
            return true;
        }
        return false;
    }

    private boolean moveLeft() {
        if (h > 0) {
            h--;
            v = 0;
            return true;
        }
        return false;
    }

    private boolean moveDown() {
        if (v + 1 < currentSection().size()) {
            v++;
            return true;
        }
        return false;
    }

    private boolean moveUp() {
        if (v > 0) {
            v--;
            return true;
        }
        return false;
    }
}
