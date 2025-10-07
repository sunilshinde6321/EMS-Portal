import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.List;

public class Main {
    public static void main(String[] args) throws Exception {
        EmployeeDAO dao = new EmployeeDAO();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

        // Add Employee
        Employee emp1 = new Employee(
                "Roy",
                59000,
                "IT",
                new Date(sdf.parse("2025-01-01").getTime()) // ✅ Must set joining date
        );
        if (dao.addEmployee(emp1)) 
        {
            System.out.println("Employee added successfully!");
        }

       
        // Fetch Employees
        List<Employee> employees = dao.getAllEmployees();
        System.out.println("\nAll Employees:");
        for (Employee emp : employees) {
            System.out.println(emp.getId() + " | " + emp.getName() + " | " + emp.getSalary() + " | " +
                    emp.getDepartment() + " | " + emp.getJoiningDate());
        }

        // Update Salary
        if (dao.updateSalary(1, 60000)) {
            System.out.println("\nSalary updated successfully!");
        }

        // Delete Employee
        if (dao.deleteEmployee(2)) {
            System.out.println("\nEmployee deleted successfully!");
        }
    }
}
