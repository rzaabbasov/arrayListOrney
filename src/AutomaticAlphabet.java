import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class AutomaticAlphabet {
    public static void main(String[] args) {
        Set<String> books = new TreeSet<>(List.of("Səfillər", "Alximik", "Cinayət və Cəza",
                "Səfillər", "Kürk Mantolu Madonna", "Balaca Şahzadə", "Alximik"));
        System.out.println(books);
    }
}
