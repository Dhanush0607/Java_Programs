
import employee.Employee;

public class EmpDemo {
    public static void main(String[] args) {
        Employee e = new Employee(0, "", 0.0);
        e.Accept();
        e.display();
        e.calculateSalary();
    }
}
