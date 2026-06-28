import java.util.Scanner;

public class EmployeeDemo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter manager name: ");
        String mName = input.next();
        System.out.print("Enter manager id: ");
        int mId = input.nextInt();
        System.out.print("Enter manager salary: ");
        double mSalary = input.nextDouble();
        System.out.print("Enter manager department: ");
        String mDept = input.next();
        Manager manager = new Manager(mName, mId, mSalary, mDept);
        manager.displayInfo();
        
        System.out.print("Enter developer name: ");
        String dName = input.next();
        System.out.print("Enter developer id: ");
        int dId = input.nextInt();
        System.out.print("Enter developer salary: ");
        double dSalary = input.nextDouble();
        System.out.print("Enter developer language: ");
        String dLang = input.next();
        Developer dev = new Developer(dName, dId, dSalary, dLang);
        dev.displayInfo();
        
        input.close();
    }
}

class Employee {
    String name;
    int id;
    double salary;
    
    Employee(String name, int id, double salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }
    
    void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Salary: " + salary);
    }
}

class Manager extends Employee {
    String department;
    
    Manager(String name, int id, double salary, String department) {
        super(name, id, salary);
        this.department = department;
    }
    
    void displayInfo() {
        super.displayInfo();
        System.out.println("Role: Manager");
        System.out.println("Department: " + department);
    }
}

class Developer extends Employee {
    String language;
    
    Developer(String name, int id, double salary, String language) {
        super(name, id, salary);
        this.language = language;
    }
    
    void displayInfo() {
        super.displayInfo();
        System.out.println("Role: Developer");
        System.out.println("Language: " + language);
    }
}