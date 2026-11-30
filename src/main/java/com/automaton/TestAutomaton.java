package com.automaton;

public class TestAutomaton {

    // Проходить рядок посимвольно і повертає кінцевий стан
    public State run(String input) {
        if (input == null) {
            throw new IllegalArgumentException("Вхідний рядок не може бути null");
        }

        State state = State.S;
        for (char symbol : input.toCharArray()) {
            state = next(state, symbol);
        }
        return state;
    }

    // Переходи між станами за схемою
    private State next(State state, char symbol) {
        return switch (state) {
            case S -> symbol == 'T' ? State.ONE : State.S;
            case ONE -> symbol == 'E' ? State.TWO : restart(symbol);
            case TWO -> symbol == 'S' ? State.THREE : restart(symbol);
            case THREE -> symbol == 'T' ? State.F : restart(symbol);
            case F -> State.F;
        };
    }

    // 'T' може почати нове слово TEST, тому стан 1, а не S
    private State restart(char symbol) {
        return symbol == 'T' ? State.ONE : State.S;
    }
}
