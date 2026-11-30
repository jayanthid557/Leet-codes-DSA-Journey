import java.util.*;
public class max_cons_one_iii {
    public static void main(String[] args) {
        max_cons_one_iii obj = new max_cons_one_iii();

        // Test Case 1
        int[] nums1 = {1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0};
        int k1 = 2;
        System.out.println("Input: nums = " + Arrays.toString(nums1) + ", k = " + k1);
        System.out.println("Output: " + obj.longestOnes(nums1, k1)); // Expected: 6
        System.out.println();

        // Test Case 2
        int[] nums2 = {0, 0, 1, 1, 0, 0, 1, 1, 1, 0, 1, 1, 0, 0, 0, 1, 1, 1, 1};
        int k2 = 3;
        System.out.println("Input: nums = " + Arrays.toString(nums2) + ", k = " + k2);
        System.out.println("Output: " + obj.longestOnes(nums2, k2)); // Expected: 10
    }

    public int longestOnes(int[] nums, int k) {
        int l = 0;
        int max = Integer.MIN_VALUE;
        int zc = 0;

        for (int r = 0; r < nums.length; r++) {
            if (nums[r] == 0) {
                zc++;
            }

            while (zc > k) {
                if (nums[l] == 0) {
                    zc--;
                }
                l++;
            }

            max = Math.max(max, r - l + 1);
        }

        return max;
    }
}
