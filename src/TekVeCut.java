import java.util.ArrayList;
public class TekVeCut {
    public static void main(String[] args){
        int[] eded={1,2,3,4,5,6,7,8,9,10};
        ArrayList<Integer> cutler=new ArrayList<>();
        ArrayList<Integer> tekler=new ArrayList<>();
        for (int i=0;i<eded.length;i++){
            if (i%2==0){
                cutler.add(i);
            }else{
                tekler.add(i);
            }
        }
        System.out.println("cutler"+cutler);
        System.out.println("tekler"+tekler);


    }
}
