package com.mycompany.blackjack1;

final class GameEngine {
    private final ConsoleUI ui;
    private final Deck deck = new Deck();
    private final BlackjackRules rules = new BlackjackRules();

    private Player player;
    private final Dealer dealer = new Dealer();

    GameEngine(ConsoleUI ui) { this.ui = ui; }



    void start() {
        ui.printBanner();
        String name = ui.prompt("Enter your player name to register: ");
        player = new Player((name == null || name.isBlank()) ? "Player" : name.trim());
        ui.println("Welcome, " + player.getName() + "!\n");

        do {
            playRound();
        } while (ui.confirm("\nPlay another round? (y/n): "));

        ui.println("\nThanks for playing. Bye!");
    }

    private void playRound() {
        player.resetHand();
        dealer.resetHand();

        // Initial deal
        player.getHand().add(deck.deal());
        dealer.getHand().add(deck.deal());
        player.getHand().add(deck.deal());
        dealer.getHand().add(deck.deal());

        // Status
        ui.println("Dealer shows: " + dealer.getHand().getCards().get(0));
        ui.println(player.getName() + "'s hand: " + player.getHand());

        // Player turn
        while (!player.getHand().isBust() && ui.confirm("Hit? (y/n): ")) {
            player.getHand().add(deck.deal());
            ui.println(player.getName() + "'s hand: " + player.getHand());
        }

        if (player.getHand().isBust()) {
            ui.println("You busted. Dealer wins.");
            return;
        }

        // Dealer turn
        ui.println("Dealer's hand: " + dealer.getHand());
        while (rules.dealerShouldHit(dealer.getHand())) {
            dealer.getHand().add(deck.deal());
            ui.println("Dealer hits: " + dealer.getHand());
        }

        // Outcome
        BlackjackRules.Outcome outcome = rules.compare(player.getHand(), dealer.getHand());
        switch (outcome) {
            case PLAYER_BUSTS:
                ui.println("You busted. Dealer wins.");
                break;
            case DEALER_BUSTS:
                ui.println("Dealer busts. You win!");
                break;
            case PLAYER_WINS:
                ui.println("You win!");
                break;
            case DEALER_WINS:
                ui.println("Dealer wins.");
                break;
            case PUSH:
                ui.println("Push (tie).");
                break;
        }

        ui.println("Final — " + player.getName() + ": " + player.getHand().bestValue()
                + " vs Dealer: " + dealer.getHand().bestValue());
    }
}