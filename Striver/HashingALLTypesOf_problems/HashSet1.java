package HashingALLTypesOf_problems;

import java.util.HashSet;

public class HashSet1 {
    public boolean conatin(int[] nums){
        HashSet<Integer> set = new HashSet();
        for(int num : nums){
            if(set.contains(num)){
                return true;

            }
            set.add(num);
        }

        return false;
    }
    public static void main(String[] args){
        int nums[] ={3 ,4 ,5};
        HashSet1 hs = new HashSet1();
        System.out.println(hs.conatin(nums));
    }
}
