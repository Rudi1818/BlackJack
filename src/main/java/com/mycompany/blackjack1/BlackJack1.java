package com.mycompany.blackjack1;

public class BlackJack1 {
    public static void main(String[] args) {
        ConsoleUI ui = new ConsoleUI(System.in, System.out);
        GameEngine engine = new GameEngine(ui);
        engine.start();
    }
}