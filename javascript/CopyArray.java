public class CopyArray {
    public static void main(String[] args) {
        int[] arr1 = {12, 45, 7, 89, 23, 56};  // Original array

        // Step 1: Create a new array of the same size
        int[] arr2 = new int[arr1.length];

        // Step 2: Copy elements one by one
        for (int i = 0; i < arr1.length; i++) {
            arr2[i] = arr1[i];
        }

        // Print copied array
        System.out.print("Copied array: ");
        for (int num : arr2) {
            System.out.print(num + " ");
        }
    }
}
