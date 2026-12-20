package HashingALLTypesOf_problems;

public class Bruteforce {
    public boolean contiansDuplicate(int[] nums){
        for(int i=0;i<nums.length;i++){
            for(int j =0;j<nums.length;j++){
                if(nums[i]==nums[j]){
                    return true;
                }
            }
        }
        return false;
    }
    public static void main(String[] args){
        int nums[] ={1,3,5,6,7};
        Bruteforce bf = new Bruteforce();

        System.out.println(bf.contiansDuplicate(nums));
    }
}
