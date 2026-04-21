interface Switchable {
    void turnOn();
    void turnOff();
}

class TV implements Switchable {
    @Override
    public void turnOn() {
        System.out.println("TV is now ON");
    }

    @Override
    public void turnOff() {
        System.out.println("TV is now OFF");
    }
}

class AirConditioner implements Switchable {
    @Override
    public void turnOn() {
        System.out.println("Air Conditioner is now ON");
    }

    @Override
    public void turnOff() {
        System.out.println("Air Conditioner is now OFF");
    }
}

public class ApplianceTest {
    public static void main(String[] args) {
        Switchable tv = new TV();
        Switchable ac = new AirConditioner();

        tv.turnOn();
        tv.turnOff();

        ac.turnOn();
        ac.turnOff();
    }
}