import java.util.*;

public class Max_sub_with_equal_prod {

    public static void main(String[] args) {
        Max_sub_with_equal_prod obj = new Max_sub_with_equal_prod();

        // Test Case 1
        int[] nums1 = {1, 2, 1, 2, 1, 1, 1};
        System.out.println("Input: " + Arrays.toString(nums1));
        System.out.println("Output: " + obj.maxLength(nums1)); // Expected: 5
        System.out.println();

        // Test Case 2
        int[] nums2 = {2, 3, 4, 5, 6};
        System.out.println("Input: " + Arrays.toString(nums2));
        System.out.println("Output: " + obj.maxLength(nums2)); // Expected: 3
        System.out.println();

        // Test Case 3
        int[] nums3 = {1, 2, 3, 1, 4, 5, 1};
        System.out.println("Input: " + Arrays.toString(nums3));
        System.out.println("Output: " + obj.maxLength(nums3)); // Expected: 5
    }

    public int maxLength(int[] nums) {
        int n = nums.length;
        int maxLen = Math.min(n, 2);
        int left = 0;
        long currentProd = 1;

        for (int right = 0; right < n; right++) {
            while (gcd(currentProd, nums[right]) > 1) {
                currentProd /= nums[left];
                left++;
            }
            currentProd *= nums[right];
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }

    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}
