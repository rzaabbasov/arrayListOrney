import java.util.ArrayList;
import java.util.Arrays;

public class Indeks {
    public static void main(String[] args){
        ArrayList<Integer> ededler=new ArrayList<>(Arrays.asList(5, 12, 3, 5, 8, 9, 5, 14,12,18));
        int eded=5;
        ArrayList<Integer> indeksler = new ArrayList<>();
        for (int i=0;i<ededler.size();i++){
            if (eded== ededler.get(i)){
                indeksler.add(i);
            }
        }
        System.out.println("Element bu indekslərdə tapıldı:"+indeksler);
    }
}
