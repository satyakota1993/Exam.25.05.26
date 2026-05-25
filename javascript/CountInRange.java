public class CountInRange {
    public static void main(String[] args) {
        int[] arr = {12, 45, 7, 89, 23, 56, 100};  // Example array
        int L = 20;   // Lower bound
        int R = 60;   // Upper bound

        int count = 0;

        // Loop through the array
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] >= L && arr[i] <= R) {   // Check if element is within [L, R]
                count++;
            }
        }

        System.out.println("Number of elements in range [" + L + ", " + R + "]: " + count);
    }
}
