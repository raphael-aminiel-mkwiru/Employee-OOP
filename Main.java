public class Main {
    public static void main(String[] args) {
        Employee m1 = new Manager("Raphael","M1", 1500000, 1000000);
        Employee c1 = new Cashier("Frank", "C1", 5000000, 1000,2000);
        
        m1.displayInfo();
        c1.displayInfo();
    }
}
abstract class Employee {
    private String name;
    private String id;
    private double baseSalary;
    
    public Employee(String name, String id, double baseSalary) {
        this.name = name;
        this.id = id;
        this.baseSalary = baseSalary;
    }
    public String getName() { return name;  }
    public String getid() { return id;    }
    public double getBaseSalary() { return baseSalary;  }   
    
    public void setBaseSalary(double baseSalary) {
        if (baseSalary > 0) {
            this.baseSalary = baseSalary;
        }
    }
    public abstract double calculateSalary();
    
    public void displayInfo() {
        System.out.println(name + " (ID: " + id + ") earns a total of " + calculateSalary());
    }
}

class Manager extends Employee {
    private double bonus;
    public Manager(String name, String id, double baseSalary, double bonus) {
        super(name, id, baseSalary);
        this.bonus = bonus;
    }
    @Override
    public double calculateSalary() {
        return getBaseSalary() + bonus;
    }
}

class Cashier extends Employee {
    private double hoursWorked;
    private double overtimeRate;
    public Cashier(String name, String id, double baseSalary, double hoursWorked, double overtimeRate){
        super(name, id, baseSalary);
        this.hoursWorked = hoursWorked;
        this.overtimeRate = overtimeRate;
    }
    
    @Override
    public double calculateSalary() {
        double overtimePay = 0;
        if (hoursWorked > 160) {
            overtimePay = (hoursWorked - 160) * overtimeRate;
        }
        return getBaseSalary() + overtimePay;
    }
}
