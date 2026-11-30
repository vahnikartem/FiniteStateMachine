package com.automaton;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TestAutomatonTest {

    private final TestAutomaton automaton = new TestAutomaton();

    // Основні випадки
    @ParameterizedTest(name = "\"{0}\" -> {1}")
    @CsvSource({
            "abcTESTabc, F",
            "abcTES, 3",
            "TEST, F",
            "TESTabc, F",
            "abcTEST, F",
            "'', S",
            "abc, S",
            "T, 1",
            "TE, 2",
            "TES, 3",
            "Tx, S",
            "TEx, S",
            "TESx, S",
            "test, S",
            "TeST, 1",
            "TESTxyz TEST, F"
    })
    void functionalCases(String input, String expected) {
        assertEquals(expected, automaton.run(input).toString());
    }

    // Завдання 3: рядки, де автомат за схемою не доходив до F
    @ParameterizedTest(name = "\"{0}\" -> {1}")
    @CsvSource({
            "TTEST, F",
            "TTTTEST, F",
            "TETEST, F",
            "TESTEST, F",
            "abcTETESTabc, F",
            "TT, 1",
            "TET, 1",
            "TETE, 2"
    })
    void restartOnLetterT(String input, String expected) {
        assertEquals(expected, automaton.run(input).toString());
    }

    @Test
    void nullInput() {
        assertThrows(IllegalArgumentException.class, () -> automaton.run(null));
    }
}
