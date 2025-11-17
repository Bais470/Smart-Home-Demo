import java.util.*;
class Device {
    String id, name, network;
    boolean power;

    Device(String id, String name) {
        this.id = id;
        this.name = name;
        this.power = false;
        this.network = "Not Connected";
    }

    void connect(String net) {
        network = net;
        System.out.println(name + " connected to " + network);
    }

    void turnOn() {
        power = true;
        System.out.println(name + " is ON.");
    }

    void turnOff() {
        power = false;
        System.out.println(name + " is OFF.");
    }

    void showStatus() {
        System.out.println(name + " | Power: " + (power ? "ON" : "OFF") + " | Network: " + network);
    }
}
class SmartLight extends Device {
    SmartLight(String id, String name) { super(id, name); }

    void turnOn() {
        power = true;
        System.out.println(name + " Light ON | Brightness: 70% | Color: Warm White");
    }
}
class SmartFan extends Device {
    int speed = 1;
    SmartFan(String id, String name) { super(id, name); }

    void turnOn() {
        power = true;
        System.out.println(name + " Fan ON | Speed: " + speed);
    }
}
class SmartThermostat extends Device {
    double temp = 22;

    SmartThermostat(String id, String name) { super(id, name); }

    void setTemp(double t) {
        temp = t;
        System.out.println(name + " set to " + temp + "°C");
    }

    void setTemp(double value, String unit) {
        if (unit.equalsIgnoreCase("F"))
            temp = (value - 32) * 5 / 9;
        else temp = value;
        System.out.println(name + " set to " + temp + "°C");
    }

    void turnOn() {
        power = true;
        System.out.println(name + " Thermostat ON | Temp: " + temp + "°C");
    }
}
class SmartHome {
    ArrayList<Device> list = new ArrayList<>();

    void add(Device d) { list.add(d); }

    void turnAllOn() {
        System.out.println("\nTurning ON all devices:");
        for (Device d : list) d.turnOn();
    }

    void turnAllOff() {
        System.out.println("\nTurning OFF all devices:");
        for (Device d : list) d.turnOff();
    }

    void showAll() {
        System.out.println("\n--- Device Status ---");
        for (Device d : list) d.showStatus();
    }
}

public class SmartHomeDemo {
    public static void main(String[] args) {
        SmartHome home = new SmartHome();

        SmartLight light = new SmartLight("L01", "Room Light");
        SmartFan fan = new SmartFan("F01", "Ceiling Fan");
        SmartThermostat thermo = new SmartThermostat("T01", "Thermostat");

        home.add(light);
        home.add(fan);
        home.add(thermo);

        light.connect("Home_WiFi");
        fan.connect("Home_WiFi");
        thermo.connect("Home_WiFi");

        thermo.setTemp(24);
        thermo.setTemp(75, "F");

        home.turnAllOn();
        home.showAll();
        home.turnAllOff();
    }
}
