// Find min flips to make all 0s or all 1s

public class flips {
    public static int minFlips(int[] nums) { // Added 'static'
        int count0 = 0, count1 = 0;

        // Count 0s and 1s
        for (int n : nums) {
            if (n == 0)
                count0++;
            else
                count1++;
        }

        // Return smaller count
        return Math.min(count0, count1);
    }

    public static void main(String[] args) {
        int[] nums = {1, 0, 0, 1, 1}; // Input array
        int result = minFlips(nums);  // Call function
        System.out.println("Output: " + result); // Print result
    }
}