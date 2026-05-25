public class SumEvenIndices {
    public static void main(String[] args) {
        int[] arr = {12, 45, 7, 89, 23, 56};  // Example array

        int sum = 0;

        // Loop through the array
        for (int i = 0; i < arr.length; i++) {
            if (i % 2 == 0) {   // Check if index is even
                sum += arr[i];  // Add element at even index
            }
        }

        System.out.println("Sum of elements at even indices: " + sum);
    }
}
