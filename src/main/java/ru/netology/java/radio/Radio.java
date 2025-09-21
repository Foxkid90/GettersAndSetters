package ru.netology.java.radio;

public class Radio {
    private int currentRadioStationNumber;
    private int currentSoundVolumeLevel;
    // private int quantityOfRadioStations = 10;
    private int quantityOfRadioStations;

    // private int maxNewQuantityOfRadioStations = 50;
    // private int minNewQuantityOfRadioStations = 1;

    private int maxSoundVolumeLevel = 100;
    private int minSoundVolumeLevel = 0;

    private int newCurrentRadioStationMaxNumber;
    private int newCurrentRadioStationMinNumber = 0;

    public Radio(int quantityOfRadioStations) {
        this.quantityOfRadioStations = quantityOfRadioStations;
        this.newCurrentRadioStationMaxNumber = quantityOfRadioStations - 1;
    }

    public Radio() {
        this.quantityOfRadioStations = 10;
        this.newCurrentRadioStationMaxNumber = quantityOfRadioStations - 1;
    }

    // РАЗДЕЛ РАБОТЫ С РАДИОСТАНЦИЯМИ
//    public void setRadioStationsQuantity(int newQuantityOfRadioStations) {
//
//        if (newQuantityOfRadioStations > maxNewQuantityOfRadioStations) {
//            return;
//        }
//
//        if (newQuantityOfRadioStations < minNewQuantityOfRadioStations) {
//            return;
//        }
//        quantityOfRadioStations = newQuantityOfRadioStations;
//    }

    public int getRadioStationsQuantity() {
        return quantityOfRadioStations;
    }


    public int getRadioStationNumber() {
        return currentRadioStationNumber;
    }

    public void setRadioStationNumber(int newCurrentRadioStationNumber) {

        if (newCurrentRadioStationNumber > newCurrentRadioStationMaxNumber) {
            return;
        }

        if (newCurrentRadioStationNumber < newCurrentRadioStationMinNumber) {
            return;
        }
        currentRadioStationNumber = newCurrentRadioStationNumber;
    }

    public void next() {
        if (currentRadioStationNumber < newCurrentRadioStationMaxNumber) {
            currentRadioStationNumber = currentRadioStationNumber + 1;
        } else {
            currentRadioStationNumber = 0;
        }
    }

    public void prev() {
        if (currentRadioStationNumber > newCurrentRadioStationMinNumber) {
            currentRadioStationNumber = currentRadioStationNumber - 1;
        } else {
            currentRadioStationNumber = quantityOfRadioStations - 1;
        }
    }

    // РАЗДЕЛ РАБОТЫ С УРОВНЕМ ГРОМКОСТИ
    public int getSoundVolumeLevel() {
        return currentSoundVolumeLevel;
    }

    public void setSoundVolumeLevel(int newSoundVolumeLevel) {

        if (newSoundVolumeLevel > maxSoundVolumeLevel) {
            return;
        }

        if (newSoundVolumeLevel < minSoundVolumeLevel) {
            return;
        }

        currentSoundVolumeLevel = newSoundVolumeLevel;
    }

    public void increase() {

        if (currentSoundVolumeLevel < maxSoundVolumeLevel) {
            currentSoundVolumeLevel = currentSoundVolumeLevel + 1;
        }
    }

    public void decrease() {

        if (currentSoundVolumeLevel > minSoundVolumeLevel) {
            currentSoundVolumeLevel = currentSoundVolumeLevel - 1;
        }
    }


}
