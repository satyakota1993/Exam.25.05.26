public class CountOddElements {
    public static void main(String[] args) {
        int[] arr = {12, 45, 7, 89, 23, 56, 100};  // Example array

        int count = 0;

        // Loop through the array
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 != 0) {   // Check if element is NOT divisible by 2
                count++;             // Increment counter
            }
        }

        System.out.println("Number of odd elements: " + count);
    }
}
