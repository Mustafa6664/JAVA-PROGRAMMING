abstract class Subject {
    abstract void study();
}

class Math extends Subject {
    @Override
    void study() {
        System.out.println("Studying Mathematics: Solving equations.");
    }
}

class English extends Subject {
    @Override
    void study() {
        System.out.println("Studying English: Reading literature.");
    }
}

public class SubjectTest {
    public static void main(String[] args) {
        Subject math = new Math();
        Subject english = new English();

        math.study();
        english.study();
    }
}