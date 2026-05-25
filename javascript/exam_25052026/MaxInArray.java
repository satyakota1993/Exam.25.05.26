package exam_25052026;

public class MaxInArray {
    public static void main(String[] args) {
        int[] arr = {12, 45, 7, 89, 23, 56};  // Example array

        // Assume the first element is the maximum initially
        int max = arr[0];

        // Traverse the array
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];  // Update max if current element is larger
            }
        }

        System.out.println("Maximum element in the array is: " + max);
    }
}
