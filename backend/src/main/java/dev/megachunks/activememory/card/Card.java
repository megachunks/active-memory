package dev.megachunks.activememory.card;

import dev.megachunks.activememory.deck.Deck;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Card {
    @Id
    @GeneratedValue
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "deck_id", nullable = false)
    private Deck deck;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CardKind kind;
    @Column(nullable = false, length = 5000)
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