import java.util.ArrayList;
public class Seherler {
    public static void main(String args[]){
  String[] seherler={"baki","lenkeran","masalli","quba","astara","qusar","bilesuvar"};
        ArrayList<String> herfSayi=new ArrayList<>();
        for (int i=0;i< seherler.length;i++){
            if (seherler[i].length()>5){
                herfSayi.add(seherler[i]);
            }
        }
        for (int i = 0; i < herfSayi.size(); i++) {
            System.out.println(herfSayi.get(i));
        }
    }
}
