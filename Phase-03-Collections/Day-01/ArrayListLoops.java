import java.util.ArrayList;
import java.util.List;

public class ArrayListLoops {

    public static void main(String[] args) {

        ArrayList<String> students = new ArrayList<>(List.of("Rahul", "Ajay", "Kiran", "Suresh"));
        for (String student : students) {
            System.out.println(student);
        }
    }
}