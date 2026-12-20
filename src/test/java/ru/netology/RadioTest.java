package ru.netology;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RadioTest {

    @ParameterizedTest
    @CsvSource({
            "-1, 5",
            "0, 0",
            "1, 1",
            "5, 5",
            "8, 8",
            "9, 9",
            "10, 5"
    })
    void shouldSetCurrentStation(int station, int expected) {
        Radio radio = new Radio();
        radio.setCurrentStation(5);

        radio.setCurrentStation(station);

        assertEquals(expected, radio.getCurrentStation());
    }

    @ParameterizedTest
    @CsvSource({
            "0, 1",
            "5, 6",
            "8, 9",
            "9, 0"
    })
    void shouldSwitchToNextStation(int station, int expected) {
        Radio radio = new Radio();
        radio.setCurrentStation(station);

        radio.next();

        assertEquals(expected, radio.getCurrentStation());
    }

    @ParameterizedTest
    @CsvSource({
            "9, 8",
            "5, 4",
            "1, 0",
            "0, 9"
    })
    void shouldSwitchToPreviousStation(int station, int expected) {
        Radio radio = new Radio();
        radio.setCurrentStation(station);

        radio.prev();

        assertEquals(expected, radio.getCurrentStation());
    }

    @ParameterizedTest
    @CsvSource({
            "0, 1",
            "50, 51",
            "99, 100",
            "100, 100"
    })
    void shouldIncreaseVolume(int volume, int expected) {
        Radio radio = new Radio();

        for (int i = 0; i < volume; i++) {
            radio.increaseVolume();
        }

        radio.increaseVolume();

        assertEquals(expected, radio.getCurrentVolume());
    }

    @ParameterizedTest
    @CsvSource({
            "100, 99",
            "50, 49",
            "1, 0",
            "0, 0"
    })
    void shouldDecreaseVolume(int volume, int expected) {
        Radio radio = new Radio();

        for (int i = 0; i < volume; i++) {
            radio.increaseVolume();
        }

        radio.decreaseVolume();

        assertEquals(expected, radio.getCurrentVolume());
    }

    @Test
    void shouldHaveDefaultValues() {
        Radio radio = new Radio();

        assertEquals(0, radio.getCurrentStation());
        assertEquals(0, radio.getCurrentVolume());
    }
}