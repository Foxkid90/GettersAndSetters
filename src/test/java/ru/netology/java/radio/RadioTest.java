package ru.netology.java.radio;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class RadioTest {


    // РАЗДЕЛ РАБОТЫ С РАДИОСТАНЦИЯМИ - Задано пользователем - 40 штук
    Radio radio = new Radio(40);

//    @Test
//    public void shouldSetRadioStationsQuantity() {
//
//        radio.setRadioStationsQuantity(40);
//
//        int expected = 40;
//        int actual = radio.getRadioStationsQuantity();
//
//        Assertions.assertEquals(expected, actual);
//    }

    @Test
    public void shouldGetRadioStationsGivenQuantity() {

        int expected = 40;
        int actual = radio.getRadioStationsQuantity();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldGetCurrentRadioStationNumber() {

        int expected = 0;
        int actual = radio.getRadioStationNumber();

        Assertions.assertEquals(expected, actual);

    }

    @Test
    public void shouldSetCurrentRadioStationNumberThirtyEight() { // Эквивалентные группы / граничные значения: 38

        radio.setRadioStationNumber(38);

        int expected = 38;
        int actual = radio.getRadioStationNumber();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldSetCurrentRadioStationNumberThirtyNine() { // Эквивалентные группы / граничные значения: 39

        radio.setRadioStationNumber(39);

        int expected = 39;
        int actual = radio.getRadioStationNumber();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldSetCurrentRadioStationNumberForty() { // Эквивалентные группы / граничные значения: 40

        radio.setRadioStationNumber(40);

        int expected = 0;
        int actual = radio.getRadioStationNumber();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldSetCurrentRadioStationNumberMinusOne() { // Эквивалентные группы / граничные значения: -1

        radio.setRadioStationNumber(-1);

        int expected = 0;
        int actual = radio.getRadioStationNumber();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldSetCurrentRadioStationNumberZero() { // Эквивалентные группы / граничные значения: 0

        radio.setRadioStationNumber(0);

        int expected = 0;
        int actual = radio.getRadioStationNumber();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldSetCurrentRadioStationNumberOne() { // Эквивалентные группы / граничные значения: 1

        radio.setRadioStationNumber(1);

        int expected = 1;
        int actual = radio.getRadioStationNumber();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldSwitchToTheNextRadioStation_currentStationThirtyEight() { // Эквивалентные группы / граничные значения: 38

        radio.setRadioStationNumber(38);

        radio.next();

        int expected = 39;
        int actual = radio.getRadioStationNumber();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldSwitchToTheNextRadioStation_currentStationThirtyNine() { // Эквивалентные группы / граничные значения: 39

        radio.setRadioStationNumber(39);

        radio.next();

        int expected = 0;
        int actual = radio.getRadioStationNumber();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldSwitchToThePreviousRadioStation_currentStationOne() { // Эквивалентные группы / граничные значения: 1

        radio.setRadioStationNumber(1);

        radio.prev();

        int expected = 0;
        int actual = radio.getRadioStationNumber();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldSwitchToThePreviousRadioStation_Zero_givenQuantity() { // Эквивалентные группы / граничные значения: 0

        radio.setRadioStationNumber(0);

        radio.prev();

        int expected = 39;
        int actual = radio.getRadioStationNumber();

        Assertions.assertEquals(expected, actual);
    }

    // РАЗДЕЛ РАБОТЫ С УРОВНЕМ ГРОМКОСТИ
    @Test
    public void shouldGetSoundVolumeLevel() {

        int expected = 0;
        int actual = radio.getSoundVolumeLevel();

        Assertions.assertEquals(expected, actual);

    }

    @Test
    public void shouldSetSoundVolumeLevelOneHundredOne() { // Эквивалентные группы / граничные значения: 101

        radio.setSoundVolumeLevel(101);

        int expected = 0;
        int actual = radio.getSoundVolumeLevel();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldSetSoundVolumeLevelOneHundred() { // Эквивалентные группы / граничные значения: 100

        radio.setSoundVolumeLevel(100);

        int expected = 100;
        int actual = radio.getSoundVolumeLevel();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldSetSoundVolumeLevelNinetyNine() { // Эквивалентные группы / граничные значения: 99

        radio.setSoundVolumeLevel(99);

        int expected = 99;
        int actual = radio.getSoundVolumeLevel();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldSetSoundVolumeLevelMinusOne() { // Эквивалентные группы / граничные значения: -1

        radio.setSoundVolumeLevel(-1);

        int expected = 0;
        int actual = radio.getSoundVolumeLevel();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldSetSoundVolumeLevelZero() { // Эквивалентные группы / граничные значения: 0

        radio.setSoundVolumeLevel(0);

        int expected = 0;
        int actual = radio.getSoundVolumeLevel();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldSetSoundVolumeLevelOne() { // Эквивалентные группы / граничные значения: 1

        radio.setSoundVolumeLevel(1);

        int expected = 1;
        int actual = radio.getSoundVolumeLevel();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldIncreasedVolumeLevelNinetyNine() { // Эквивалентные группы / граничные значения: 99

        radio.setSoundVolumeLevel(99);

        radio.increase();

        int expected = 100;
        int actual = radio.getSoundVolumeLevel();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldIncreasedVolumeLevelOneHundred() { // Эквивалентные группы / граничные значения: 100

        radio.setSoundVolumeLevel(100);

        radio.increase();

        int expected = 100;
        int actual = radio.getSoundVolumeLevel();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldDecreasedVolumeLeveZero() { // Эквивалентные группы / граничные значения: 0

        radio.setSoundVolumeLevel(0);

        radio.decrease();

        int expected = 0;
        int actual = radio.getSoundVolumeLevel();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldDecreasedVolumeLeveOne() { // Эквивалентные группы / граничные значения: 1

        radio.setSoundVolumeLevel(1);

        radio.decrease();

        int expected = 0;
        int actual = radio.getSoundVolumeLevel();

        Assertions.assertEquals(expected, actual);
    }

    // РАЗДЕЛ РАБОТЫ С РАДИОСТАНЦИЯМИ - Количество радиостанций по умолчанию - 10 (НЕ задано пользователем)

    @Test
    public void shouldGetRadioStationsUnknownQuantity() {
        Radio radio = new Radio();

        int expected = 10;
        int actual = radio.getRadioStationsQuantity();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldSetCurrentRadioStationNumberEight() {// Эквивалентные группы / граничные значения: 8
        Radio radio = new Radio();

        radio.setRadioStationNumber(8);

        int expected = 8;
        int actual = radio.getRadioStationNumber();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldSetCurrentRadioStationNumberNine() { // Эквивалентные группы / граничные значения: 9
        Radio radio = new Radio();

        radio.setRadioStationNumber(9);

        int expected = 9;
        int actual = radio.getRadioStationNumber();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldSetCurrentRadioStationNumberTen() { // Эквивалентные группы / граничные значения: 10
        Radio radio = new Radio();

        radio.setRadioStationNumber(10);

        int expected = 0;
        int actual = radio.getRadioStationNumber();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldSwitchToTheNextRadioStation_currentStationNine() { // Эквивалентные группы / граничные значения: 9
        Radio radio = new Radio();

        radio.setRadioStationNumber(9);

        radio.next();

        int expected = 0;
        int actual = radio.getRadioStationNumber();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldSwitchToThePreviousRadioStation_Zero_unknownQuantity() { // Эквивалентные группы / граничные значения: 0
        Radio radio = new Radio();

        radio.setRadioStationNumber(0);

        radio.prev();

        int expected = 9;
        int actual = radio.getRadioStationNumber();

        Assertions.assertEquals(expected, actual);
    }
}
