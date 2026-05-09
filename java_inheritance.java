// Base class
class Employee {
    String name;
    int employeeId;
    double salary;

    Employee(String name, int employeeId, double salary) {
        this.name = name;
        this.employeeId = employeeId;
        this.salary = salary;
    }

    void displayDetails() {
        System.out.println("Name       : " + name);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Base Salary: " + salary);
    }
}

// Subclass 1
class FullTimeEmployee extends Employee {
    double bonus;

    FullTimeEmployee(String name, int employeeId, double salary, double bonus) {
        super(name, employeeId, salary);
        this.bonus = bonus;
    }

    @Override
    void displayDetails() {
        System.out.println("\n--- Full-Time Employee ---");
        super.displayDetails();
        System.out.println("Bonus      : " + bonus);
        System.out.println("Total Salary: " + (salary + bonus));
    }
}

// Subclass 2
class PartTimeEmployee extends Employee {
    int hoursWorked;
    double hourlyRate;

    PartTimeEmployee(String name, int employeeId, double salary,
                     int hoursWorked, double hourlyRate) {
        super(name, employeeId, salary);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    void displayDetails() {
        System.out.println("\n--- Part-Time Employee ---");
        super.displayDetails();
        System.out.println("Hours Worked: " + hoursWorked);
        System.out.println("Hourly Rate : " + hourlyRate);
        System.out.println("Total Pay   : " + (hoursWorked * hourlyRate));
    }
}

// Main class
public class java_inheritance {
    public static void main(String[] args) {
        FullTimeEmployee emp1 = new FullTimeEmployee("Rahul", 101, 50000, 10000);
        PartTimeEmployee emp2 = new PartTimeEmployee("Priya", 102, 0, 80, 150);

        emp1.displayDetails();
        emp2.displayDetails();
    }
}


// EXECUTION PART :-

// --- Full-Time Employee ---
// Name       : Rahul
// Employee ID: 101
// Base Salary: 50000.0
// Bonus      : 10000.0
// Total Salary: 60000.0

// --- Part-Time Employee ---
// Name       : Priya
// Employee ID: 102
// Base Salary: 0.0
// Hours Worked: 80
// Hourly Rate : 150.0
// Total Pay   : 12000.0