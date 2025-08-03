import java.util.HashSet;
import java.util.Set;

public class HashSetExample {
    public static void main(String[] args) {
        Set<String> uniqueErrors = new HashSet<>();
        uniqueErrors.add("NullPointerException");
        uniqueErrors.add("IOException");
        uniqueErrors.add("ElementNotFoundException");
        uniqueErrors.add("NullPointerException");

        System.out.println("Уникальные ошибки: " + uniqueErrors);

        System.out.println("Размер набора: " + uniqueErrors.size());

        System.out.println("Содержит IOException? " + uniqueErrors.contains("IOException"));

        uniqueErrors.remove("NullPointerException");
        System.out.println("После удаления NullPointerException: " + uniqueErrors);

        System.out.println("Все уникальные ошибки:");
        for (String error : uniqueErrors) {
            System.out.println("- " + error);
        }
    }
}