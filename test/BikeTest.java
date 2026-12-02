import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BikeTest {

    @Test
    public void testThatBikeCanBeTurnedOn(){
        Bike myBike = new Bike();

        String expected = "on";
        assertEquals(expected, myBike.SwitchOn());
    }

    @Test
    public void testThatBikeCanBeTurnedOff(){
        Bike myBike = new Bike();

        String expected = "off";
        assertEquals(expected, myBike.SwitchOff());
    }

   @Test
    public void testThatBikeCanBeAcceleratedInGearOne(){
        Bike myBike = new Bike();
        myBike.goToSpeed(15);
        int expected = 16;
        assertEquals(expected, myBike.Accelerated());
    }

    @Test
    public void testThatBikeCanBeAcceleratedInGearTwo(){
        Bike myBike = new Bike();
        myBike.goToSpeed(24);
        int expected = 26;
        assertEquals(expected, myBike.Accelerated());
    }

    @Test
    public void testThatBikeCanBeAcceleratedInGearThree(){
        Bike myBike = new Bike();
        myBike.goToSpeed(35);
        int expected = 38;
        assertEquals(expected, myBike.Accelerated());
    }

    @Test
    public void testThatBikeCanBeAcceleratedInGearFour(){
        Bike myBike = new Bike();
        myBike.goToSpeed(44);
        int expected = 48;
        assertEquals(expected, myBike.Accelerated());
    }

    @Test
    public void testThatBikeCanBeDeceleratedInGearOne(){
        Bike myBike = new Bike();
        myBike.goToSpeed(15);
        int expected = 14;
        assertEquals(expected, myBike.Decelerated());
    }

    @Test
    public void testThatBikeCanBeDeceleratedInGearTwo(){
        Bike myBike = new Bike();
        myBike.goToSpeed(24);
        int expected = 22;
        assertEquals(expected, myBike.Decelerated());
    }

    @Test
    public void testThatBikeCanBeDeceleratedInGearThree(){
        Bike myBike = new Bike();
        myBike.goToSpeed(35);
        int expected = 32;
        assertEquals(expected, myBike.Decelerated());
    }

    @Test
    public void testThatBikeCanBeDeceleratedInGearFour(){
        Bike myBike = new Bike();
        myBike.goToSpeed(44);
        int expected = 40;
        assertEquals(expected, myBike.Decelerated());
    }
}
