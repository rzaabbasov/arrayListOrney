import java.util.ArrayList;

public class Qiymetler {
    public static void main(String[] args){
        int[] qiymetler = {45, 90, 90, 60, 90, 90, 30, 55, 90};
        int a=0;
        ArrayList<Integer> kecenQiymeler=new ArrayList<>();
        for (int i=0;i<qiymetler.length;i++){
            if (60<=qiymetler[i]){
                kecenQiymeler.add(qiymetler[i]);
            }
        }
        for (int i = 0; i < kecenQiymeler.size(); i++) {
            a += kecenQiymeler.get(i);
        }
        double arza = (double) a / kecenQiymeler.size();
        System.out.println(arza);
    }
}
