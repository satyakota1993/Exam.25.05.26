public class SumFirstLastN {
    public static void main(String[] args) {
        int[] arr = {12, 45, 7, 89, 23, 56, 99, 101};  // Example array
        int N = 3;  // Number of elements to sum from start and end

        int sumFirst = 0;
        int sumLast = 0;

        // Sum of first N elements
        for (int i = 0; i < N; i++) {
            sumFirst += arr[i];
        }

        // Sum of last N elements
        for (int i = arr.length - N; i < arr.length; i++) {
            sumLast += arr[i];
        }

        int total = sumFirst + sumLast;

        System.out.println("Sum of first " + N + " elements: " + sumFirst);
        System.out.println("Sum of last " + N + " elements: " + sumLast);
        System.out.println("Combined sum: " + total);
    }
}
