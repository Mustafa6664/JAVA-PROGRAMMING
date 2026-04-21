// Exercise 4: Employee

class Employee {
    double calculateSalary() {
        return 0;
    }
}

class FullTimeEmployee extends Employee {
    @Override
    double calculateSalary() {
        return 5000;
    }
}

class PartTimeEmployee extends Employee {
    @Override
    double calculateSalary() {
        return 2000;
    }
}

public class TestEmployee {
    public static void main(String[] args) {

        Employee e1 = new FullTimeEmployee();
        Employee e2 = new PartTimeEmployee();

        System.out.println("Full Time Salary: " + e1.calculateSalary());
        System.out.println("Part Time Salary: " + e2.calculateSalary());
    }
}