package dev.megachunks.activememory.deck;

import java.util.Set;

import dev.megachunks.activememory.card.Card;
import dev.megachunks.activememory.tag.Tag;

public class Deck {
    private Long id;
    private String name;
    private Set<Card> cards;
    private Set<Tag> tags;

    public Deck() {
    }

    public Deck(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<Card> getCards() {
        return cards;
    }

    public Set<Tag> getTags() {
        return tags;
    }

    public void addTag(Tag tag) {
        this.tags.add(tag);
    }

    public void removeTag(Tag tag) {
        this.tags.remove(tag);
    }
}
