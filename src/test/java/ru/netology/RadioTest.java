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
    @ParameterizedTest
    @CsvSource({
            "30, -1, 2",
            "30, 0, 0",
            "30, 1, 1",
            "30, 15, 15",
            "30, 28, 28",
            "30, 29, 29",
            "30, 30, 2",
            "5, 4, 4",
            "5, 5, 2"
    })
    void shouldSetStationWithCustomCount(int count, int station, int expected) {
        Radio radio = new Radio(count);
        radio.setCurrentStation(2);

        radio.setCurrentStation(station);

        assertEquals(expected, radio.getCurrentStation());
    }

    @ParameterizedTest
    @CsvSource({
            "30, 0, 1",
            "30, 15, 16",
            "30, 28, 29",
            "30, 29, 0",
            "5, 4, 0",
            "1, 0, 0"
    })
    void shouldSwitchNextWithCustomCount(int count, int station, int expected) {
        Radio radio = new Radio(count);
        radio.setCurrentStation(station);

        radio.next();

        assertEquals(expected, radio.getCurrentStation());
    }

    @ParameterizedTest
    @CsvSource({
            "30, 29, 28",
            "30, 15, 14",
            "30, 1, 0",
            "30, 0, 29",
            "5, 0, 4",
            "1, 0, 0"
    })
    void shouldSwitchPreviousWithCustomCount(int count, int station, int expected) {
        Radio radio = new Radio(count);
        radio.setCurrentStation(station);

        radio.prev();

        assertEquals(expected, radio.getCurrentStation());
    }

    @Test
    void shouldHaveDefaultValuesWithCustomCount() {
        Radio radio = new Radio(30);

        assertEquals(0, radio.getCurrentStation());
        assertEquals(0, radio.getCurrentVolume());
    }
}