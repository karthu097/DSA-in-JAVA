import java.util.*;

public class Hashing_Hashmaps {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int [n];
        for(int i =0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<n;i++){
            if(map.containsKey(arr[i])){
                map.put(arr[i],map.get(arr[i]) + 1);
            }else{
                map.put(arr[i],1);
            }
        }
        for(int key : map.keySet()){
            System.out.println(key + "->" +map.get(key));
        }
        for(int i =0;i<n;i++){
        map.put(arr[i] , map.getOrDefault(arr[i] ,0)+1);
        }
        int maxFreq = 0;
        int ans = -1;
        for(int key:map.keySet()){
            if(map.get(key) > maxFreq){
                maxFreq = map.get(key);
                ans = key;
            }
        }
        System.out.println("Element" + ans);
        System.out.println("Frequency" + maxFreq);
    }
}
