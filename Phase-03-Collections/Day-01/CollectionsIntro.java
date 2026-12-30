import java.util.ArrayList;

public class CollectionsIntro {

    public static void main(String[] args) {

        ArrayList<String> students = new ArrayList<>();

        students.add("Ravi");
        students.add("Raju");
        students.add("Kiran");
        students.add("Vignesh");
        students.remove("Raju");

        System.out.println(students);
        System.out.println("Size of the ArrayList: " + students.size());
    }
}
