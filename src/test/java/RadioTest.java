import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class RadioTest {

    @Test
    public void currentStation() {
        Radio radio = new Radio();

        radio.setCurrentStation(6);

        int expected = 6;
        int actual = radio.getCurrentStation();

        Assertions.assertEquals(expected, actual);
    }


    @Test
    public void next() {
        Radio radio = new Radio();
        radio.setCurrentStation(6);

        radio.nextStation();

        int expected = 7;
        int actual = radio.getCurrentStation();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void nextStationAfter9() {
        Radio radio = new Radio();
        radio.setCurrentStation(9);

        radio.nextStation();

        int expected = 0;
        int actual = radio.getCurrentStation();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void prev() {
        Radio radio = new Radio();
        radio.setCurrentStation(9);

        radio.prevStation();

        int expected = 8;
        int actual = radio.getCurrentStation();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void stationLessThan0() {
        Radio radio = new Radio();
        radio.setCurrentStation(-1);

        int expected = 0;
        int actual = radio.getCurrentStation();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void stationLargerThan9() {
        Radio radio = new Radio();
        radio.setCurrentStation(10);

        radio.prevStation();

        int expected = 9;
        int actual = radio.getCurrentStation();

        Assertions.assertEquals(expected, actual);
    }


    @Test
    public void maxStation() {
        Radio radio = new Radio();
        radio.setCurrentStation(9);

        int expected = 9;
        int actual = radio.getCurrentStation();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void aboveMaximumStation() {
        Radio radio = new Radio();
        radio.setCurrentStation(16);

        radio.prevStation();

        int expected = 9;
        int actual = radio.getCurrentStation();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void minStation() {
        Radio radio = new Radio();
        radio.setCurrentStation(0);

        int expected = 0;
        int actual = radio.getCurrentStation();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void belowMinimumStation() {
        Radio radio = new Radio();
        radio.setCurrentStation(-6);

        int expected = 0;
        int actual = radio.getCurrentStation();

        Assertions.assertEquals(expected, actual);
    }



    @Test
    public void currentVolume() {
        Radio radio = new Radio();

        radio.setCurrentVolume(50);

        int expected = 50;
        int actual = radio.getCurrentVolume();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void augment() {

        Radio radio = new Radio();
        radio.setCurrentVolume(50);

        radio.augmentVolume();

        int expected = 51;
        int actual = radio.getCurrentVolume();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void decrement() {

        Radio radio = new Radio();
        radio.setCurrentVolume(50);

        radio.decrementVolume();

        int expected = 49;
        int actuale = radio.getCurrentVolume();

        Assertions.assertEquals(expected, actuale);
    }

    @Test
    public void maxVolume() {

        Radio radio = new Radio();
        radio.setCurrentVolume(100);

        int expected = 100;
        int actuale = radio.getCurrentVolume();

        Assertions.assertEquals(expected, actuale);
    }

    @Test
    public void volumeAboveMaximum() {

        Radio radio = new Radio();
        radio.setCurrentVolume(110);

        radio.decrementVolume();

        int expected = 100;
        int actuale = radio.getCurrentVolume();

        Assertions.assertEquals(expected, actuale);
    }

    @Test
    public void minVolume() {

        Radio radio = new Radio();
        radio.setCurrentVolume(0);

        int expected = 0;
        int actuale = radio.getCurrentVolume();

        Assertions.assertEquals(expected, actuale);
    }

    @Test
    public void volumeIsLessThanMin() {

        Radio radio = new Radio();
        radio.setCurrentVolume(-1);

        int expected = 0;
        int actuale = radio.getCurrentVolume();

        Assertions.assertEquals(expected, actuale);
    }

}
