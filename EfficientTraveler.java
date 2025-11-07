// Define a public class named EfficientTraveler
public class EfficientTraveler {

    // Define a static method named farthestCity that takes:
    // an array of integers (nums) representing energy costs to reach each city,
    // and an integer (initialEnergy) representing the traveler's starting energy.
    public static int farthestCity(int[] nums, int initialEnergy) {

        // Create a variable 'energy' and set it equal to the initialEnergy value.
        int energy = initialEnergy;

        // Loop through each city (using its index 'i')
        for (int i = 0; i < nums.length; i++) {

            // Subtract the energy cost of the current city from the traveler's energy.
            energy -= nums[i];

            // Check if the traveler's energy has dropped below zero.
            if (energy < 0) {

                // If yes, the traveler cannot reach this city.
                // So return the index of the previous city (i - 1), which was the last reachable one.
                return i - 1;
            }
        }

        // If the loop completes, it means the traveler reached all cities.
        // Return last index for city (nums.length - 1).
        return nums.length - 1;
    }
    public static void main(String[] args) {

        // Create integer array 'nums' that holds the energy cost for each city.
        int[] nums = {4, 2, 6, 3, 5};

        // Create a variable 'initialEnergy' that stores the total starting energy.
        int initialEnergy = 10;
        // Store the result (the farthest city index) in the variable 'result'.
        int result = farthestCity(nums, initialEnergy);

        // Print out the farthest city index to the console.
        System.out.println("Farthest city index: " + result);
    }
}
