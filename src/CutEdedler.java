import java.util.ArrayList;
import java.util.List;

public class CutEdedler {
    public static void main(String[] args){
        List<Integer> ededler=new ArrayList<>(List.of(15, 8, 23, 42, 7, 16, 4));
        List<Integer> cutEdedler=new ArrayList<>();
        for (Integer eded:ededler){
            if (eded%2==0){
                cutEdedler.add(eded);
            }
        }
        int max=cutEdedler.get(0);
        for (Integer enboyuk:cutEdedler) {
            if(max<enboyuk){
               max=enboyuk;

            }
        }
        System.out.println(max);
    }
}
