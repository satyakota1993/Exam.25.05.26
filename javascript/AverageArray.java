public class AverageArray {
    public static void main(String[] args) {
        int[] arr = {12, 45, 7, 89, 23, 56};  // Example array

        int sum = 0;

        // Step 1: Calculate the sum
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }

        // Step 2: Divide by total number of elements
        double average = (double) sum / arr.length;

        System.out.println("Average of all elements: " + average);
    }
}
