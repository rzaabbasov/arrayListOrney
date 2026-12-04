import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Seherler {
    public static void main(String args[]){
  ArrayList<String> seherler=new ArrayList<>(List.of("Bakı", "Gəncə", "Bakı", "Sumqayıt", "Gəncə"));
        Set<String> tekrarlananlar=new HashSet<>(seherler);
        System.out.println(tekrarlananlar);
    }
}
