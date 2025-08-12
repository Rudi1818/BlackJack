package com.mycompany.blackjack1;

import java.util.*;

// Kept package-private to stay within 4 files and avoid public-class/file-name constraints.

enum Suit { CLUBS, DIAMONDS, HEARTS, SPADES }

enum Rank {
    TWO(2), THREE(3), FOUR(4), FIVE(5), SIX(6), SEVEN(7),
    EIGHT(8), NINE(9), TEN(10), JACK(10), QUEEN(10), KING(10), ACE(11);
    private final int value;
    Rank(int v) { this.value = v; }
    int getValue() { return value; }
}

final class Card {
    private final Rank rank;
    private final Suit suit;

    Card(Rank rank, Suit suit) {
        this.rank = Objects.requireNonNull(rank);
        this.suit = Objects.requireNonNull(suit);
    }

    Rank getRank() { return rank; }
    Suit getSuit() { return suit; }
    int value() { return rank.getValue(); }

    @Override public String toString() { return rank + " of " + suit; }
}

final class Deck {
    private final List<Card> cards = new ArrayList<>();
    private final Random rng;

    Deck() { this(new Random()); }

    Deck(Random rng) {
        this.rng = Objects.requireNonNull(rng);
        reset();
    }

    void reset() {
        cards.clear();
        for (Suit s : Suit.values()) {
            for (Rank r : Rank.values()) {
                cards.add(new Card(r, s));
            }
        }
        shuffle();
    }

    void shuffle() { Collections.shuffle(cards, rng); }

    Card deal() {
        if (cards.isEmpty()) reset();
        return cards.remove(cards.size() - 1);
    }

    int size() { return cards.size(); }
}

final class Hand {
    private final List<Card> cards = new ArrayList<>();

    void add(Card c) { cards.add(Objects.requireNonNull(c)); }
    void clear() { cards.clear(); }

    List<Card> getCards() { return Collections.unmodifiableList(cards); }

    int bestValue() {
        int sum = 0, aces = 0;
        for (Card c : cards) {
            sum += c.value();
            if (c.getRank() == Rank.ACE) aces++;
        }
        // Downgrade Aces from 11 to 1 while needed
        while (sum > 21 && aces > 0) { sum -= 10; aces--; }
        return sum;
    }

    boolean isBlackjack() { return cards.size() == 2 && bestValue() == 21; }
    boolean isBust() { return bestValue() > 21; }

    @Override public String toString() { return cards + " (" + bestValue() + ")"; }
}

final class Player {
    private final String name;
    private final Hand hand = new Hand();

    Player(String name) {
        this.name = (name == null || name.isBlank()) ? "Player" : name;
    }

    String getName() { return name; }
    Hand getHand() { return hand; }
    void resetHand() { hand.clear(); }
}

final class Dealer {
    private final Hand hand = new Hand();
    Hand getHand() { return hand; }
    void resetHand() { hand.clear(); }
}

final class BlackjackRules {
    enum Outcome { PLAYER_BUSTS, DEALER_BUSTS, PLAYER_WINS, DEALER_WINS, PUSH }

    boolean dealerShouldHit(Hand dealerHand) {
        // Dealer hits strictly below 17; stands on 17 (soft or hard).
        return dealerHand.bestValue() < 17;
    }

    Outcome compare(Hand player, Hand dealer) {
        if (player.isBust()) return Outcome.PLAYER_BUSTS;
        if (dealer.isBust()) return Outcome.DEALER_BUSTS;
        int p = player.bestValue(), d = dealer.bestValue();
        if (p > d) return Outcome.PLAYER_WINS;
        if (p < d) return Outcome.DEALER_WINS;
        return Outcome.PUSH;
    }
}