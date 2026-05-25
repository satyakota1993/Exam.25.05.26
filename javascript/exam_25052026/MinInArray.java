package exam_25052026;


public class MinInArray {
    public static void main(String[] args) {
        int[] arr = {12, 45, 7, 89, 23, 56};  // Example array

        // Assume the first element is the smallest initially
        int min = arr[0];

        // Traverse the array
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];  // Update min if current element is smaller
            }
        }

        System.out.println("Smallest element in the array is: " + min);
    }
}
