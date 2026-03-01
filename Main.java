import java.util.ArrayList;
import java.util.Collection;

abstract class Employee {
    private String name;
    private int id;

    public Employee(String name, int id) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("name can not be empty");
        }
        this.name = name;
        if (id <= 0) {
            throw new IllegalArgumentException("Id can not be either 0 or less than 0");
        }
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public abstract double calculateSalary();

    @Override
    public String toString() {
        return "Employee [name =" + name + ", id=" + id + ", salary=" + calculateSalary() + "]";
    }

}

class fullTimeEmployee extends Employee {
    private double monthlySalray;

    public fullTimeEmployee(String name, int id, double monthlySalray) {
        super(name, id);
        if (monthlySalray <= 0) {
            throw new IllegalArgumentException("Monthly salary can not be either 0 or negative");
        }

        this.monthlySalray = monthlySalray;
    }

    @Override
    public double calculateSalary() {
        return monthlySalray;
    }
}

class partTimeEmployee extends Employee {
    private int hoursWorked;
    private double hourlyRate;

    public partTimeEmployee(String name, int id, int hoursWorked, double hourlyRate) {
        super(name, id);
        if (hourlyRate <= 0) {
            throw new IllegalArgumentException("Hourly Rate can not be either 0 or negative");
        }
        this.hourlyRate = hourlyRate;
        // if (hoursWorked <= 0 || hoursWorked >= 24) {
        //     throw new IllegalArgumentException("hoursWorked can not be either 0 or more than 24");
        // }
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculateSalary() {
        return hourlyRate * hoursWorked;
    }
}



class payrollSystem {
    private ArrayList<Employee> empList;

    public payrollSystem() {
        empList = new ArrayList<>();
    }

    // Adding a new Employee
    public void addEmployee(Employee employee) {
        if (employee == null) {
            throw new IllegalArgumentException("Employee object can not be null");
        }
        empList.add(employee);
    }

    // Removing an employee

    public void removeEmployee(int id) {
        Employee employeeToRemove = null;
        for (Employee employee : empList) {
            if (employee.getId() == id) {
                employeeToRemove = employee;
                break;
            }
        }
        if (employeeToRemove != null) {
            empList.remove(employeeToRemove);
        }
    }

    // Show Employee
    public void displayEmployee() {
        for (Employee emp : empList) {
            System.out.println(emp);
        }
       
    }
}

public class Main {
    public static void main(String[] args) {
        try {
            
             payrollSystem PayrollSystem = new payrollSystem();
       fullTimeEmployee emp1 = new fullTimeEmployee("Ujjwal Gupta", 1, 150000.00);
       partTimeEmployee emp2  = new partTimeEmployee("Krishna Gupta", 2, 50, 100000.00);
       fullTimeEmployee emp3 = new fullTimeEmployee("Shagun", 3, 200000.00);
       PayrollSystem.addEmployee(emp1);
       PayrollSystem.addEmployee(emp2);
       PayrollSystem.addEmployee(emp3);

      // System.out.println("Initial Employee Details  => ");
      // PayrollSystem.displayEmployee();
       PayrollSystem.removeEmployee(2);
       System.out.println("Updated Employee List");
       PayrollSystem.displayEmployee();


        } catch (Exception e) {
            // TODO: handle exception

            System.out.println("Error Occured => "+e);
        }
    }
}