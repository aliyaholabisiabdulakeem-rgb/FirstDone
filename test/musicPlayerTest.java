import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class musicPlayerTest {

    @Test
    void testTurnMusicPlayerOn() {
        MusicPlayer mp = new MusicPlayer();
        assertEquals("ON", mp.TurnOn());
    }

    @Test
    void testTurnMusicPlayerOff() {
        MusicPlayer mp = new MusicPlayer();
        mp.TurnOn();
        assertEquals("OFF", mp.TurnOff());
    }

    @Test
    void testPlayMusic() {
        MusicPlayer mp = new MusicPlayer();
        mp.TurnOn();
        assertTrue(mp.play());
    }

    @Test
    void testPauseMusic() {
        MusicPlayer mp = new MusicPlayer();
        mp.TurnOn();
        mp.play();
        assertFalse(mp.pause());
    }


    @Test
    void testIncreaseVolume() {
        MusicPlayer mp = new MusicPlayer();
        mp.TurnOn();
        assertEquals(6, mp.IncreaseVolume());
    }

    @Test
    void testReduceVolume() {
        MusicPlayer mp = new MusicPlayer();
        mp.TurnOn();
        assertEquals(4, mp.reduceVolume());
    }

    @Test
    void testMuteMusicPlayer() {
        MusicPlayer mp = new MusicPlayer();
        mp.TurnOn();
        mp.mute();
        assertTrue(mp.isMuted());
        assertEquals(0, mp.volume);
    }

    @Test
    void testUnmuteMusicPlayer() {
        MusicPlayer mp = new MusicPlayer();
        mp.TurnOn();
        mp.mute();
        mp.unmute();
        assertFalse(mp.isMuted());
        assertEquals(5, mp.volume);
    }
}
