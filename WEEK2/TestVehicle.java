// Exercise 3: Dynamic Method Dispatch

public class TestVehicle {
    public static void main(String[] args) {

        Vehicle v = new Car();  // Upcasting
        v.move();  // Calls Car's version

    }
}