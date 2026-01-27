import com.java.assignment.employees.Developer;
import com.java.assignment.employees.Manager;
import com.java.assignment.utilities.EmployeeUtilities;

public class AssignmentMain {
    public static void main(String[] args) {
        Manager manager = new Manager("Alice", 101, 80000, "HR");
        Developer developer = new Developer("Bob", 102, 60000, "Java");

        manager.displayManagerDetails();
        developer.displayDeveloperDetails();

        EmployeeUtilities.incrementSalary(manager, 5000);
        EmployeeUtilities.incrementSalary(developer, 3000);

        EmployeeUtilities.printEmployeeInfo(manager);
        EmployeeUtilities.printEmployeeInfo(developer);
    }
}
