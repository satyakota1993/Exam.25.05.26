public class CountOccurrences {
    public static void main(String[] args) {
        int[] arr = {12, 45, 7, 89, 23, 56, 23, 7, 23};  // Example array
        int target = 23;  // Number to count

        int count = 0;

        // Traverse the array
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                count++;  // Increment counter if target is found
            }
        }

        System.out.println("Number " + target + " occurs " + count + " times in the array.");
    }
}
