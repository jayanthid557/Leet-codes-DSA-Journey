import java.util.*;

public class Replace_elements_array {

    public static int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> m = new HashMap<>();
        
        // Store each number and its index
        for (int i = 0; i < nums.length; i++) {
            m.put(nums[i], i);
        }
        
        // Apply each replacement operation
        for (int i = 0; i < operations.length; i++) {
            int oldV = operations[i][0];
            int newV = operations[i][1];
            
            if (m.containsKey(oldV)) {
                int idx = m.get(oldV);
                m.remove(oldV);
                m.put(newV, idx);
                nums[idx] = newV;
            }
        }
        
        return nums;
    }

    public static void main(String[] args) {
        // Test Case 1
        int[] nums1 = {1, 2, 4, 6};
        int[][] operations1 = {{1, 3}, {4, 7}, {6, 1}};
        System.out.println("Output 1: " + Arrays.toString(arrayChange(nums1, operations1))); // [3, 2, 7, 1]

        // Test Case 2
        int[] nums2 = {1, 2};
        int[][] operations2 = {{1, 3}, {2, 1}, {3, 2}};
        System.out.println("Output 2: " + Arrays.toString(arrayChange(nums2, operations2))); // [2, 1]
    }
}
