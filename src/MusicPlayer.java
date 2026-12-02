public class MusicPlayer {
    public String Switch = "OFF";
    public int volume = 5;
    public boolean isPlaying = false;

    private int volumeBeforeMute = 5;
    private boolean isMuted = false;

    public String TurnOn() {
        Switch = "ON";
        return Switch;
    }

    public String TurnOff() {
        Switch = "OFF";
        isPlaying = false;
        return Switch;
    }

    public boolean play() {
        if (Switch.equals("ON")) isPlaying = true;
        return isPlaying;
    }

    public boolean pause() {
        if (Switch.equals("ON")) isPlaying = false;
        return isPlaying;
    }

    public int IncreaseVolume() {
        if (Switch.equals("ON") && !isMuted && volume < 100) {
            volume++;
        }
        return volume;
    }

    public int reduceVolume() {
        if (Switch.equals("ON") && !isMuted && volume > 0){
            volume--;
        }
        return volume;
    }

    public void mute() {
        if (Switch.equals("ON") && !isMuted) {
            volumeBeforeMute = volume;
            volume = 0;
            isMuted = true;
        }
    }

    public void unmute() {
        if (Switch.equals("ON") && isMuted) {
            volume = volumeBeforeMute;
            isMuted = false;
        }
    }

    public boolean isMuted() {
        return isMuted;
    }
}


