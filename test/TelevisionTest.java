import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TelevisionTest {
    @Test
    void testTurnTvOn() {
        Television tv = new Television();
        assertEquals("ON", tv.TurnOn());
    }

    @Test
    void testTurnTvOff() {
        Television tv = new Television();
        tv.TurnOn();
        assertEquals("OFF", tv.TurnOff());
    }

    @Test
    void testChangeTvChannel() {
        Television tv = new Television();
        tv.TurnOn();
        tv.changeChannel(5);
        assertEquals(5, tv.channel);
    }

    @Test
    void testIncreaseTvVolume() {
        Television tv = new Television();
        tv.TurnOn();
        assertEquals(11, tv.IncreaseVolume());
    }

    @Test
    void testReduceTvVolume() {
        Television tv = new Television();
        tv.TurnOn();
        assertEquals(9, tv.reduceVolume());
    }

    @Test
    void testMuteTv() {
        Television tv = new Television();
        tv.TurnOn();
        tv.muteTv();
        assertTrue(tv.isMuted());
        assertEquals(0, tv.volume);
    }

    @Test
    void testUnmuteTv() {
        Television tv = new Television();
        tv.TurnOn();
        tv.muteTv();
        tv.unmuteTv();
        assertFalse(tv.isMuted());
        assertEquals(10, tv.volume);
    }
}


