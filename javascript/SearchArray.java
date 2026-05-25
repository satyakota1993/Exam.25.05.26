public class SearchArray {
    public static void main(String[] args) {
        int[] arr = {12, 45, 7, 89, 23, 56};  // Example array
        int target = 23;                      // Number to search for

        boolean found = false;

        // Traverse the array
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                found = true;
                break;  // Exit loop once found
            }
        }

        if (found) {
            System.out.println("Target " + target + " exists in the array.");
        } else {
            System.out.println("Target " + target + " does not exist in the array.");
        }
    }
}
