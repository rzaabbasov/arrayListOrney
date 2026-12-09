import java.util.*;

public class TekrarlananAdlar {
    public static void main(String[] args){
        List<String> adlar=new ArrayList<>(List.of("Kamran","leyla","KAMRAN","Aysel","Leyla","Murad"));
        Set<String> dublikatlar=new HashSet<>();
        for (String rza:adlar){
            dublikatlar.add(rza.toLowerCase());
        }
    }
}
