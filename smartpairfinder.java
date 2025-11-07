// Check if any pair adds up to k

public class smartpairfinder {
    public static boolean hasPair(int[] nums, int k) {
        // Check all pairs
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == k) // if sum equals k
                    return true;
            }
        }
        return false; // no such pair found
    }

    public static void main(String[] args) {
        int[] nums = {3, 5, 1, 7}; // input array
        int k = 8; // target sum
        boolean result = hasPair(nums, k); // call function
        System.out.println("Output: " + result); // print result
    }
}
