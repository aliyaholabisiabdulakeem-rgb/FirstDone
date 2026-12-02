public class Television {
    public String Switch = "OFF";
    public int volume = 10;
    public int channel = 1;

    private int volumeBeforeMute = 10;
    private boolean isMuted = false;

    public String TurnOn() {
        Switch = "ON";
        return Switch;
    }

    public String TurnOff() {
        Switch = "OFF";
        return Switch;
    }

    public int IncreaseVolume() {
        if (Switch.equals("ON") && !isMuted && volume < 100) volume++;
        return volume;
    }

    public int reduceVolume() {
        if (Switch.equals("ON") && !isMuted && volume > 0) volume--;
        return volume;
    }

    public void muteTv() {
        if (Switch.equals("ON") && !isMuted) {
            volumeBeforeMute = volume;
            volume = 0;
            isMuted = true;
        }
    }

    public void unmuteTv() {
        if (Switch.equals("ON") && isMuted) {
            volume = volumeBeforeMute;
            isMuted = false;
        }
    }

    public void changeChannel(int newChannel) {
        if (Switch.equals("ON")) channel = newChannel;
    }

    public boolean isMuted() {
        return isMuted;
    }
}

