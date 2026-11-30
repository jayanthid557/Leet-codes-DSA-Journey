import java.util.Arrays;

public class gcd_array {

    public static void main(String[] args) {
        gcd_array obj = new gcd_array();

        // Test Case 1
        int[] nums1 = {2, 5, 6, 9, 10};
        System.out.println("Input: " + Arrays.toString(nums1));
        System.out.println("Output: " + obj.findGCD(nums1)); // Expected: 2 (min = 2, max = 10)
        System.out.println();

        // Test Case 2
        int[] nums2 = {7, 5, 6, 8, 3};
        System.out.println("Input: " + Arrays.toString(nums2));
        System.out.println("Output: " + obj.findGCD(nums2)); // Expected: 1 (min = 3, max = 8)
        System.out.println();

        // Test Case 3
        int[] nums3 = {3, 3};
        System.out.println("Input: " + Arrays.toString(nums3));
        System.out.println("Output: " + obj.findGCD(nums3)); // Expected: 3 (min = 3, max = 3)
    }

    public int findGCD(int[] nums) {
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for (int num : nums) {
            min = Math.min(min, num);
            max = Math.max(max, num);
        }

        return gcd(min, max);
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}
