public class PrintGreaterThan {
    public static void main(String[] args) {
        int[] arr = {12, 45, 7, 89, 23, 56};  // Example array
        int threshold = 30;                   // Value to compare against

        System.out.println("Elements greater than " + threshold + ":");

        // Loop through the array
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > threshold) {   // Check if element exceeds threshold
                System.out.println("Index " + i + " → " + arr[i]);
            }
        }
    }
}
