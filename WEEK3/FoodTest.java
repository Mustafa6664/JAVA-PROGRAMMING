abstract class Food {
    abstract void taste();
}

class Rice extends Food {
    @Override
    void taste() {
        System.out.println("Rice tastes soft and mild.");
    }
}

class Pizza extends Food {
    @Override
    void taste() {
        System.out.println("Pizza tastes cheesy and savory.");
    }
}

public class FoodTest {
    public static void main(String[] args) {
        Food rice = new Rice();
        Food pizza = new Pizza();

        rice.taste();
        pizza.taste();
    }
}