import java.util.HashMap;

public class firstRepaet {
    public static void main(String[] args){
        int arr[] = {10,5,4,6,7};
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int num:arr){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        for(int num:arr){
            if(map.get(num)>1){
                System.out.println(num);
                return;
            }
        }
        System.out.println(-1);
    }
}
