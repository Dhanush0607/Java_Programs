package employee;
import java.util.Scanner;
public class Employee {

    private int empId;
    private String empName;
    private double basicSalary;

    public Employee(int id,String name,double sal){
        empId = id;
        empName = name;
        basicSalary = sal;
    }
    public void Accept(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Employee Id: ");
        empId = sc.nextInt();
        System.out.println("Enter Employee Name: ");
        empName = sc.next();
        System.out.println("Enter Basic Salary: ");
        basicSalary = sc.nextDouble();
        sc.close();
    }

    public void calculateSalary(){
        double hra = 0.2 * basicSalary;
        double da = 0.1 * basicSalary;
        double grossSalary = basicSalary + hra + da;
        System.out.println("\nHRA: " + hra);
        System.out.println("DA: " + da);
        System.out.println("Gross Salary: " + grossSalary);
    }
    public void display(){
        System.out.println("Employee Id: " + empId);
        System.out.println("Employee Name: " + empName);
        System.out.println("Basic Salary: " + basicSalary);
    }
}
