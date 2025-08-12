package com.mycompany.blackjack1;

import java.io.InputStream;
import java.io.PrintStream;
import java.util.Scanner;

final class ConsoleUI {
    private final Scanner in;
    private final PrintStream out;

    ConsoleUI(InputStream input, PrintStream output) {
        this.in = new Scanner(input);
        this.out = output;
    }

    void printBanner() {
        out.println("=== Blackjack ===");
        out.println("Goal: get as close to 21 as possible without going over.");
        out.println("Face cards = 10; Aces = 11 or 1. Dealer hits below 17, stands on 17.\n");
    }

    String prompt(String msg) {
        out.print(msg);
        return in.nextLine();
    }

    boolean confirm(String msg) {
        out.print(msg);
        String s = in.nextLine().trim().toLowerCase();
        return !s.isEmpty() && s.charAt(0) == 'y';
    }

    void println(String msg) { out.println(msg); }
}