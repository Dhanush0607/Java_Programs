class Programmer {
    void work(){
        System.out.println("Manages People");
    }
}

class Manager extends Programmer {
    void work(){
        System.out.println("Writes Program!");
    }
}

public class Employee {
    float salary;

    float calculateSalary(float baseSalary,float bonus){
        salary = baseSalary + bonus;
        return salary;     
    }
    float calculateSalary(float baseSalary, int bonusPercentage) {
        salary = baseSalary + (baseSalary * bonusPercentage / 100);
        return salary;
    }
    public static void main(String[] args) {
        Employee employee = new Employee();
        System.out.println(employee.calculateSalary(100000.00f, 1000.00f));
        System.out.println(employee.calculateSalary(10000, 10));
        Manager man = new Manager();
        man.work();
    }
}

