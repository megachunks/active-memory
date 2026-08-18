package dev.megachunks.activememory.card;

import dev.megachunks.activememory.deck.Deck;

public class Card {
    private Long id;
    private Deck deck;
    private CardKind kind;
    private String content;

    public Card() {
    }

    public Card(Deck deck, CardKind kind, String content) {
        this.deck = deck;
        this.kind = kind;
        this.content = content;
    }
    
    public Long getId() {
        return id;
    }

    public Deck getDeck() {
        return deck;
    }

    public void setDeck(Deck deck) {
        this.deck = deck;
    }

    public CardKind getKind() {
        return kind;
    }

    public void setKind(CardKind kind) {
        this.kind = kind;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public enum CardKind {
        QUESTION,
        CLOZE
    }
}