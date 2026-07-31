import java.util.ArrayList;
import java.util.Scanner;

class Employee {
    private int id;
    private String name;
    private String department;
    private double salary;

     Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    public void display() {
        System.out.println("ID : "+id);
        System.out.println("NAME : "+name);
        System.out.println("DEPARTMENT : "+department);
        System.out.println("SALARY : "+salary);
    }
}
  class Main {
     static ArrayList<Employee> employees = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        employees.add(new Employee(101, "KUMAR", " SENIOR ENGINEER", 75000));
        employees.add(new Employee(102, "RAHUL", "JUNIOR ENGINEER", 55000));
        employees.add(new Employee(103, "MUSKAN", "HR", 100000));
        employees.add(new Employee(104, "FARHANA", "MANAGER", 85000));
        employees.add(new Employee(105, "RAJI", "SENIOR ENGINEER", 75000));
        employees.add(new Employee(106, "NAHILA", "TRAINEE", 30000));
        employees.add(new Employee(107, "NISA", "TRAINEE", 30000));
        employees.add(new Employee(108, "VIDHYA", "TRAINEE", 30000));
        employees.add(new Employee(109, "SAIF", "PCB DESIGNER", 80000));
        employees.add(new Employee(110, "ASHRAF", "PCB DESIGNER", 80000));

        int choice;
        do {
            System.out.println("      ==================       ");
            System.out.println("   ABC TECHNOLOGIES PVT.LTD    ");
            System.out.println("  EMPLOYEE MANAGEMENT SYSTEM   ");
            System.out.println("      ==================       ");
            System.out.println();
            System.out.println("1. Admin Login");
            System.out.println("2. Employee Portal");
            System.out.println("3. Exit");
            System.out.print("Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    adminLogin();
                    break;
                case 2:
                    employeePortal();
                    break;
                case 3:
                    System.out.println(" ThankYou! ");
                    break;
                default:
                    System.out.println("Invalid choice.");
                    break;
            }
        } while (choice != 3);
    }
      static void adminLogin() {
        System.out.print("Enter Username: ");
        String user = sc.nextLine();
        System.out.print("Enter Password: ");
        String pass = sc.nextLine();

        if (user.equals("admin") && pass.equals("admin123")) {
            System.out.println("Login Successful!");
            adminMenu();
        }
        else {
            System.out.println("Invalid Admin Credentials.");
        }
    }

      static void adminMenu() {
        int choice;
        do {
            System.out.println("------ ADMIN DASHBOARD ------");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee by ID");
            System.out.println("4. Search Employee by Name");
            System.out.println("5. Update Department");
            System.out.println("6. Update Salary");
            System.out.println("7. Remove Employee");
            System.out.println("8. View Employees Department-Wise");
            System.out.println("9. Count Total Employees");
            System.out.println("10. Logout");
            System.out.print("Choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            System.out.println("---------------------");
            switch (choice) {
                case 1:
                    addEmployee();
                    break;
                case 2:
                    viewAll();
                    break;
                case 3:
                    searchById();
                    break;
                case 4:
                    searchByName();
                    break;
                case 5:
                    updateDepartment();
                    break;
                case 6:
                    updateSalary();
                    break;
                case 7:
                    removeEmployee();
                    break;
                case 8:
                    viewByDepartment();
                    break;
                case 9:
                    System.out.println("Total Employees: " + employees.size());
                    break;
                case 10:
                    System.out.println("Logged out.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 10);
    }

        static void addEmployee() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Department: ");
        String dept = sc.nextLine();
        System.out.print("Enter Salary: ");
        double salary = sc.nextDouble();
        sc.nextLine();

        employees.add(new Employee(id, name, dept, salary));
        System.out.println("Employee added!");
    }

       static void viewAll() {
        System.out.println("------ ALL EMPLOYEES ------");
        for (Employee e : employees) {
            System.out.println("***************");
            e.display();
        }
    }

       static void searchById() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        Employee e = findById(id);
        if (e != null) e.display();
        else System.out.println("Employee not found.");
    }

        static void searchByName() {
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        boolean found = false;
        for (Employee e : employees) {
            if (e.getName().equalsIgnoreCase(name)) {
                e.display();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No employee found with that name.");
        }
    }

       static void updateDepartment() {
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        Employee e = findById(id);
        if (e != null) {
            System.out.print("Enter New Department: ");
            String department=sc.nextLine();
            e.setDepartment(sc.nextLine());
            sc.nextLine();
            System.out.println("Department updated!");
        }
        else {
            System.out.println("Employee not found.");
        }
    }

       static void updateSalary() {
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        Employee e = findById(id);
        if (e != null) {
            System.out.print("Enter New Salary: ");
            e.setSalary(sc.nextDouble());
            sc.nextLine();
            System.out.println("Salary updated!");
        }
        else {
            System.out.println("Employee not found.");
        }
    }

      static void removeEmployee() {
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        Employee e = findById(id);
        if (e != null) {
            employees.remove(e);
            System.out.println("Employee removed!");
        }
        else {
            System.out.println("Employee not found.");
        }
    }

      static void viewByDepartment() {
        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        boolean found = false;

        for (Employee e : employees) {
            if (e.getDepartment().equalsIgnoreCase(dept)) {
                e.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No employees found in this department.");
        }
    }

      static void employeePortal() {
        System.out.print("Enter your Employee ID: ");
        int id = sc.nextInt();
        Employee e = findById(id);

        if (e != null) {
            System.out.println("------ YOUR PROFILE ------");
            e.display();
        }
        else {
            System.out.println("Employee not found.");
        }
    }

      static Employee findById(int id) {
        for (Employee e : employees) {
            if (e.getId()==id){
                return e;
            }
        }
        return null;
    }
}