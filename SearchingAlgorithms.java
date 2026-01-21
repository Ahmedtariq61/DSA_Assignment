public class SearchingAlgorithms {

    // Iterative Binary Search
    public static int binarySearchIterative(int[] arr, int target) {
        int low = 0, high = arr.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == target) return mid;
            else if (arr[mid] < target) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    // Recursive Binary Search
    public static int binarySearchRecursive(int[] arr, int target, int low, int high) {
        if (low > high) return -1;
        int mid = low + (high - low) / 2;
        if (arr[mid] == target) return mid;
        else if (arr[mid] < target) return binarySearchRecursive(arr, target, mid + 1, high);
        else return binarySearchRecursive(arr, target, low, mid - 1);
    }

    // Recursive Linear Search
    public static int linearSearchRecursive(int[] arr, int target, int index) {
        if (index >= arr.length) return -1;
        if (arr[index] == target) return index;
        return linearSearchRecursive(arr, target, index + 1);
    }

    // Find min using recursion
    public static int recursiveMin(int[] arr, int index) {
        if (index == arr.length - 1) return arr[index];
        int minRest = recursiveMin(arr, index + 1);
        return arr[index] < minRest ? arr[index] : minRest;
    }

    // Find max using recursion
    public static int recursiveMax(int[] arr, int index) {
        if (index == arr.length - 1) return arr[index];
        int maxRest = recursiveMax(arr, index + 1);
        return arr[index] > maxRest ? arr[index] : maxRest;
    }

    public static void main(String[] args) {
        int[] arr = {3, 8, 12, 20, 25, 30};

        System.out.println("Iterative Binary Search for 20: Index = " + binarySearchIterative(arr, 20));
        System.out.println("Recursive Binary Search for 25: Index = " + binarySearchRecursive(arr, 25, 0, arr.length - 1));
        System.out.println("Recursive Linear Search for 12: Index = " + linearSearchRecursive(arr, 12, 0));

        System.out.println("Recursive Min: " + recursiveMin(arr, 0));
        System.out.println("Recursive Max: " + recursiveMax(arr, 0));

        System.out.println("\n--- Notes ---");
        System.out.println("Binary search requires sorted data because it divides the search space in half.");
        System.out.println("\n--- Time & Space Complexity ---");
        System.out.println("Iterative Binary Search: Time O(log n), Space O(1)");
        System.out.println("Recursive Binary Search: Time O(log n), Space O(log n)");
        System.out.println("Recursive Linear Search: Time O(n), Space O(n)");
        System.out.println("Recursive Min/Max: Time O(n), Space O(n)");
    }
}
