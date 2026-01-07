interface SmartDevice {
    void turnOn();
    void turnOff();
}
class SmartLight implements SmartDevice {

    public void turnOn() {
        System.out.println("Smart Light is ON");
    }

    public void turnOff() {
        System.out.println("Smart Light is OFF");
    }
}
class SmartFan implements SmartDevice {

    public void turnOn() {
        System.out.println("Smart Fan is ON");
    }

    public void turnOff() {
        System.out.println("Smart Fan is OFF");
    }
}
public class MainQ6{
    public static void main(String[] args) {
        // Interface reference
        SmartDevice device;

        // Smart Light
        device = new SmartLight();
        device.turnOn();
        device.turnOff();

        System.out.println("----------------");

        // Smart Fan
        device = new SmartFan();
        device.turnOn();
        device.turnOff();
    }
}
