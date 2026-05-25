public class CountPosNegZero {
    public static void main(String[] args) {
        int[] arr = {12, -45, 0, 89, -23, 56, 0};  // Example array

        int positiveCount = 0;
        int negativeCount = 0;
        int zeroCount = 0;

        // Loop through the array
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 0) {
                positiveCount++;
            } else if (arr[i] < 0) {
                negativeCount++;
            } else {
                zeroCount++;
            }
        }

        System.out.println("Positive elements: " + positiveCount);
        System.out.println("Negative elements: " + negativeCount);
        System.out.println("Zero elements: " + zeroCount);
    }
}
