package com.automaton;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        TestAutomaton automaton = new TestAutomaton();
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть рядок: ");
        String input = scanner.nextLine();

        System.out.println("Кінцевий стан: " + automaton.run(input));
    }
}
