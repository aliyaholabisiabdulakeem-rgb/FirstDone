import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class acTest {

    @Test
    public void testThatWhenAnAcIsOn_itCanTurnOn() {
        acTesting ac = new acTesting();
        String expected = "on";
        assertEquals(expected, ac.SwitchOn());
    }

    @Test
    public void testThatWhenAnAcIsTurnedOff_itCanTurnOff() {
        acTesting ac = new acTesting();
        String expected = "off";
    assertEquals(expected, ac.SwitchOff());
}

    @Test
    public void testThatTemperatureCanBeIncreased() {
        acTesting ac = new acTesting();
        ac.SwitchOn();
        int expected = 17;
        assertEquals(expected, ac.increaseTemperature());
    }
    @Test
    public void testThatTemperatureCanBeDecreased() {
        acTesting ac = new acTesting();
        ac.SwitchOn();
        int expected = 16;
        assertEquals(expected, ac.reduceTemperature());
    }

    @Test
    public void testThatTemperatureCannotBeIncreasedBeyond30() {
        acTesting ac = new acTesting();
        ac.SwitchOn();
        for(int count = 0; count < 15; count++){
            ac.increaseTemperature();
       }
        int expected = 30;
        assertEquals(expected, ac.increaseTemperature());
    }

    @Test
    public void testThatAcCannotBeDecreasedBelow16() {
        acTesting ac = new acTesting();
        ac.SwitchOn();
        for(int count = 0; count <= 29; count--) {
        }
        int expected = 16;
        assertEquals(expected, ac.reduceTemperature());
    }
}