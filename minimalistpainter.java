// Find min total time after skipping one wall

public class minimalistpainter {
    public static int minTime(int[] time) {
        int total = 0, max = 0;

        // Find total time and largest wall time
        for (int t : time) {
            total += t;
            if (t > max)
                max = t;
        }

        // Skip the largest wall
        return total - max;
    }

    public static void main(String[] args) {
        int[] time = {4, 2, 3, 7}; // input times
        int result = minTime(time); // call function
        System.out.println("Output: " + result); // print result
    }
}
