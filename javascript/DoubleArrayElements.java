public class DoubleArrayElements {
    public static void main(String[] args) {
        int[] arr = {12, 45, 7, 89, 23, 56};  // Original array

        // Create a new array of the same size
        int[] doubledArr = new int[arr.length];

        // Loop through and double each element
        for (int i = 0; i < arr.length; i++) {
            doubledArr[i] = arr[i] * 2;
        }

        // Print results
        System.out.println("Original array:");
        for (int num : arr) {
            System.out.print(num + " ");
        }

        System.out.println("\nDoubled array:");
        for (int num : doubledArr) {
            System.out.print(num + " ");
        }
    }
}
