package Student;

class Employee {
    int id;        // employee ID
    String name;   // employee name
    double salary; // employee salary

    static int count = 0; // static counter

    // Method to show employee details
    void show() {
        System.out.println("Employee ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println();
    }

    // Static method to show total employees
    static void showCount() {
        System.out.println("Total Employees: " + count);
    }
}

public class EmployeeManagementSystem {
    public static void main(String[] args) {
        // Create employee objects
        Employee e1 = new Employee();
        e1.id = 101;
        e1.name = "Alice";
        e1.salary = 50000.0;
        Employee.count++;

        Employee e2 = new Employee();
        e2.id = 102;
        e2.name = "Bob";
        e2.salary = 60000.0;
        Employee.count++;

        Employee e3 = new Employee();
        e3.id = 103;
        e3.name = "Charlie";
        e3.salary = 55000.0;
        Employee.count++;

        // Display employee details
        e1.show();
        e2.show();
        e3.show();

        // Display total employee count
        Employee.showCount();
    }
}
