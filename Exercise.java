

class Employee{
    private int empid;
    private String name;
    protected double basicSalary;

    public Employee(int empid, String name, double basicSalary) {
        this.empid = empid;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    void calculateSalary(){
        System.out.println("Salary of Employee: " + basicSalary);
    }

    void displayDetails(){
        System.out.println("\n EmpID:"+empid+"\nEmp Name:"+name+"\nSalary:"+basicSalary);
    }
}

class Manager extends Employee{
    private double bonus;
    String department;
    public Manager(int empid,String name,double basicSalary,double bonus,String department){
        super(empid,name,basicSalary);
        this.bonus = bonus;
        this.department = department;
    }
    @Override 
    void calculateSalary(){
        double totalSalary = basicSalary + bonus;
        System.out.println("Total salary:"+totalSalary);
    }

    void displayDepartment(){
        System.out.println("Department:"+department);
    }
}

class Developer extends Employee{
    private double projectAllowance;

    Developer(int empid,String name,double basicSalary,double bonus,String department,double projectAllowance){
        super(empid, name, basicSalary);
        this.projectAllowance = projectAllowance;
    }

    @Override
    void calculateSalary(){
        double totalSalary = basicSalary + projectAllowance;
        System.out.println("Total salary:"+totalSalary);
    }
}
public class Exercise {
    public static void main(String[] args) {
        Manager m = new Manager(101, "Rahul", 50000, 10000, "HR");
        Developer d = new Developer(102, "Amit", 40000, 5000, "IT", 2000);

        Employee e1 = m;
        Employee e2 = d;

        System.out.println("Manager Details:");
        e1.displayDetails();
        e1.calculateSalary();

        System.out.println("\nDeveloper Details:");
        e2.displayDetails();    
        e2.calculateSalary();   
    }
}
