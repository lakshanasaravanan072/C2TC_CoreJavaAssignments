import com.swetha.assignment.employees.Manager;
import com.swetha.assignment.employees.Developer;
import com.swetha.assignment.utilities.EmployeeUtilities;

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
