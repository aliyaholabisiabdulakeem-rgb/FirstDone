public class acTesting {
    String Switch = "off";
    int temperature = 16;

    public String SwitchOn(){
        Switch = "on";
        return Switch;
    }

    public String SwitchOff(){
        Switch = "off";
        return Switch;
    }

    public int getTemperature(){
        return temperature;
    }

    public int increaseTemperature(){
        if(Switch.equals("on") && temperature < 30){
            temperature ++;
        }
        return temperature;
    }

    public int reduceTemperature(){
        if(Switch.equals("on") && temperature > 16){
            temperature --;
        }
        return temperature;
    }
}
