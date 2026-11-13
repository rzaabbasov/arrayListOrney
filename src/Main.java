import java.util.ArrayList;
import java.util.List;
public class Main {
    public static void main(String[] args) {
        List<Integer> rza=new ArrayList<Integer>();
        rza.add(10);
        rza.add(11);
        rza.add(12);
        System.out.println(rza);
        rza.set(0,15);
        System.out.println(rza);
        rza.remove(2);
        System.out.println(rza);
        System.out.println(rza.size());
        boolean azr= rza.contains(11);
        System.out.println(azr);
    }
}