
class Employee1 {
    private int empId;
    private String empName;
    private double salary;

    public void setDetails(int id, String name, double sal) {
        empId = id;
        empName = name;
        salary = sal;
    }

    public void display() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Employee Name: " + empName);
        System.out.println("Salary: " + salary);
    }
}

public class Employee1Main {
    public static void main(String[] args) {

        Employee1 e = new Employee1();

        e.setDetails(101,"kavi",2500);
        e.display();
    }
}
