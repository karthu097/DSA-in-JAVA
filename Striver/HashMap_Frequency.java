import java.util.HashSet;
import java.util.*;

public class HashMap_Frequency {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[] arr = {3 ,3, 5,5,5,4,8};
        HashSet<Integer> set = new HashSet<>();
        for(int x: arr){
            if(set.contains(x)){
                System.out.println(true);
                return;
            }
            set.add(x);
        }
        System.out.println(false);
    }
}
