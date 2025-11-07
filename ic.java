// Find index where left sum = right sum

public class ic {
    public static int findIndex(int[] nums) {
        int totalSum = 0;
        // Get total sum
        for (int num : nums)
            totalSum += num;

        int leftSum = 0;
        // Check each index
        for (int i = 0; i < nums.length; i++) {
            int rightSum = totalSum - leftSum - nums[i]; // right part

            if (leftSum == rightSum) // match found
                return i;

            leftSum += nums[i]; // update left sum
        }
        return -1; // no index found
    }

    public static void main(String[] args) {
        int[] nums = {2, 3, -1, 8, 4}; // input array
        int result = findIndex(nums); // call function
        System.out.println("Output: " + result); // print result
    }
}