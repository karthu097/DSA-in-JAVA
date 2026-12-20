import java.util.*;

public class IntersetionOf2Arrays {
    public static int Interction(int arr1[],int arr2[]) {
        HashSet<Integer> set = new HashSet<>();
        int count = 0;
        for (int i = 0; i < arr1.length; i++) {
            set.add(arr1[i]);
        }
        for (int j = 0; j < arr2.length; j++) {
            if (set.contains(arr2[j])) {
                count++;
                set.remove(arr2[j]);
            }

        }
        return count;
    }
        public static void main(String[] args){
            int arr1[] ={5 ,6,7,56,3};
            int arr2[] ={56 ,5,43,23};

            System.out.println(Interction(arr1,arr2));

        }
    }
//HashSet<Integer> Set = new HashSet<>();
//HashSet<Integer> Intersection = new HashSet<>();
//            for(int i =0;i<arr1.length;i++){
//        Set.add(arr1[i]);
//            }
//                    for(int i =0;i<arr2.length;i++){
//        if(Set.contains(arr2[i])){
//        Intersection.add(arr2[i]);
//                }
//                        }
//                        System.out.println(Intersection);
//
