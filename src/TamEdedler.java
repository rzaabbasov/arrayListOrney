import java.util.*;

public class TamEdedler {
    public static void main(String[] args) {
        List<Integer> ededler=new ArrayList<>(List.of(1,2,6,4,5,6,4,8,9));
        Set<Integer> reqemler=new LinkedHashSet<>(ededler);
        Set<Integer> tekrarlanmayan=new HashSet<>(ededler);
        System.out.println(ededler);
        System.out.println(reqemler+" LinkedHasSet elave olunma ardicıllığı qoruyur");
        System.out.println(tekrarlanmayan+" HasSet ededleri artan sıra ilə konsula çxarır");
    }
}
