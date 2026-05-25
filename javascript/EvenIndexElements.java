public class EvenIndexElements {
    public static void main(String[] args) {
        int[] arr = {12, 45, 7, 89, 23, 56};  // Example array

        System.out.println("Elements at even indices:");

        // Loop through the array
        for (int i = 0; i < arr.length; i++) {
            if (i % 2 == 0) {   // Check if index is divisible by 2
                System.out.println("Index " + i + " → " + arr[i]);
            }
        }
    }
}
