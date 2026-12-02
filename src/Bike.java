public class Bike {
    private String Switch = "off";
    private int speed = 0;

    public String SwitchOn() {
        Switch = "on";
        return Switch;
    }

    public String SwitchOff() {
        Switch = "off";
        return Switch;


    }

    public int getGear() {
        if (speed >= 0 && speed <= 20) {
            return 1;
        }
        if (speed >= 21 && speed <= 30) {
            return 2;
        }
        if (speed >= 31 && speed <= 40) {
            return 3;
        }
        return 4;
    }

    public int Accelerated() {
        if(Switch.equals("on")){
            if (getGear() == 1) {
                speed = speed + 1;
            }
            if (getGear() == 2) {
                speed = speed + 2;
            }
            if (getGear() == 3) {
                speed = speed + 3;
            }
            if (getGear() == 4) {
                speed = speed + 4;
            }
        }
        return speed;
    }


    public int Decelerated() {
        if (Switch.equals("on")) {
            if (getGear() == 1) {
                speed = speed - 1;
            }
            if (getGear() == 2) {
                speed = speed - 2;
            }
            if (getGear() == 3) {
                speed = speed - 3;
            }
            if (getGear() == 4) {
                speed = speed - 4;
            }
            if (speed < 0) {
                speed = 0;
            }
        }
        return speed;
    }


    public void goToSpeed(int targetSpeed) {
        SwitchOn();
        while (speed < targetSpeed) {
            Accelerated();
            if (speed > targetSpeed) {
                speed = targetSpeed;
                break;
            }
        }
    }
}
