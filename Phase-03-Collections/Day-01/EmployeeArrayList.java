import java.util.ArrayList;
import java.util.List;

public class EmployeeArrayList {

    public static void main(String[] args) {

        ArrayList<String> employees = new ArrayList<>(List.of("Rahul", "Ajay", "Kiran", "Suresh"));

        employees.add("Vignesh");

        // 4. Updating a student
        employees.set(1, "Arjun");

        // 5. Removing a student
        employees.remove("Kiran");

        // 6. Searching for a student
        System.out.println("Is Rahul present? " + employees.contains("Rahul"));

        // 7. Displaying final list of students
        System.out.println("Final List: " + employees);

        // 8. Displaying total students
        System.out.println("Total Students: " + employees.size());

    }
}