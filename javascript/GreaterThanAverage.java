public class GreaterThanAverage {
    public static void main(String[] args) {
        int[] arr = {12, 45, 7, 89, 23, 56};  // Example array

        // Step 1: Compute the average
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        double average = (double) sum / arr.length;

        // Step 2: Count elements greater than average
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > average) {
                count++;
            }
        }

        // Output
        System.out.println("Average value: " + average);
        System.out.println("Number of elements greater than average: " + count);
    }
}
