import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Telebeadlari {
    public static void main(String[] args){
        List<String> telebe=new ArrayList<>(List.of("ferid","samir","rufet","husen","sadiq"));
        telebe.add(2,"selim");
        telebe.remove("sadiq");
        telebe.size();
        System.out.println(telebe);
    }
}
