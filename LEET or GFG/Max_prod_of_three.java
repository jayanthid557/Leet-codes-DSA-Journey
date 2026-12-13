import java.util.*;

class Max_prod_of_three{
    public static long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        long temp1 = Math.abs((long) nums[n-1] * nums[n-2]);
        long temp2 = Math.abs((long) nums[0] * nums[1]);
        long temp3 = Math.abs((long) nums[0] * nums[n-1]);

        long mp = Math.max(temp1, temp2);
        long prod = Math.max(mp, temp3);

        return prod * 100000L;
    }

    public static void main(String[] args){
        int[] arr1 = {-4,-2,-1,-3};
        System.out.println(maxProduct(arr1));

        int[] arr2 = {0,10,0};
        System.out.println(maxProduct(arr2));
    }
}