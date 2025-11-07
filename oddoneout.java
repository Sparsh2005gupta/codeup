// Find element that appears only once

public class oddoneout {
    public static int findSingle(int[] nums) {
        int result = 0;

        // XOR all numbers (same numbers cancel out)
        for (int n : nums)
            result ^= n;

        return result; // single unique number
    }

    public static void main(String[] args) {
        int[] nums = {2, 3, 5, 4, 5, 3, 2}; // input array
        int output = findSingle(nums);      // call function
        System.out.println("Output: " + output); // print result
    }
}

