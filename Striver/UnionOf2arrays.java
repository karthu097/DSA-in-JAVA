import java.util.HashSet;

public class UnionOf2arrays {
    public static int  Union(int arr1[] , int arr2[]){
        HashSet<Integer> set  = new HashSet<>();
        for(int i=0;i<arr1.length;i++){
            set.add(arr1[i]);
        }
        for(int i=0;i<arr2.length;i++){
            set.add(arr2[i]);
        }
        System.out.println(set);
        return set.size();
    }
    public static void main(String [] args){
        int arr1[] ={3 };
        int arr2[] = {6 ,4,9,8,4,3};
        System.out.println(Union(arr1,arr2));
    }
}
