
import java.util.*;

class Hash {
    public static void majority_element(int[] nums) {
        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            if (map.containsKey(nums[i])) {
                map.put(nums[i], map.get(nums[i]) + 1);
            } else {
                map.put(nums[i], 1);
            }
        }

        for (int key : map.keySet()) {
            if (map.get(key) > n / 2) {
                System.out.println(key);
            }
        }
    }

    public static void main(String[] args) {
        int numa[] = {1, 2, 4, 4, 5, 5, 6, 7, 5, 4, 4, 5, 6};
        majority_element(numa);
    }
}
