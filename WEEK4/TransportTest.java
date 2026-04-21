interface FareCalculator {
    double calculateFare(double distance);
}

class Bus implements FareCalculator {
    @Override
    public double calculateFare(double distance) {
        return distance * 50;
    }
}

class Taxi implements FareCalculator {
    @Override
    public double calculateFare(double distance) {
        return (distance * 100) + 200;
    }
}

public class TransportTest {
    public static void main(String[] args) {
        FareCalculator bus = new Bus();
        FareCalculator taxi = new Taxi();

        double distance = 10; // example distance

        System.out.println("Bus Fare: " + bus.calculateFare(distance));
        System.out.println("Taxi Fare: " + taxi.calculateFare(distance));
    }
}