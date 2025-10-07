import java.sql.Date;

public class Employee {
    private int id;
    private String name;
    private double salary;
    private String department;
    private Date joiningDate;

    // Default constructor
    public Employee() {}

    // Parameterized constructor
    public Employee(String name, double salary, String department, Date joiningDate) {
        this.name = name;
        this.salary = salary;
        this.department = department;
        this.joiningDate = joiningDate;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public Date getJoiningDate() { return joiningDate; }
    public void setJoiningDate(Date joiningDate) { this.joiningDate = joiningDate; }
}
