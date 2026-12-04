import java.util.ArrayList;
import java.util.Arrays;
public class Dublikatlar {
    public static void main(String[] args) {
        ArrayList<String> zar = new ArrayList<>(Arrays.asList("Ali", "Aynur", "Ali", "Həsən", "Aynur", "Nigar"));
        System.out.println(adlar(zar));
    }
    public static ArrayList<String> adlar( ArrayList<String> isim){
        ArrayList<String> yoxla=new ArrayList<>();
        for (int i=0;i<isim.size();i++){
            String rza= isim.get(i);
           if (yoxla.contains(rza)==false){
               yoxla.add(rza);
           }
        }
        return yoxla;
    }


}
