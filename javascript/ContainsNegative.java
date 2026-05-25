public class ContainsNegative {
    public static void main(String[] args) {
        int[] arr = {12, 45, -7, 89, 23, 56};  // Example array

        boolean hasNegative = false;

        // Loop through the array
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 0) {   // Check if element is less than 0
                hasNegative = true;
                break;          // Exit loop immediately once found
            }
        }

        if (hasNegative) {
            System.out.println("Array contains a negative number.");
        } else {
            System.out.println("Array does not contain any negative numbers.");
        }
    }
}
