public class RecursionProblems {

    public static int factorial(int n) {
        if (n == 0) return 1;
        return n * factorial(n - 1);
    }

    public static int fibonacci(int n) {
        if (n == 0) return 0;
        if (n == 1) return 1;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static int sumArray(int[] arr, int index) {
        if (index == arr.length) return 0;
        return arr[index] + sumArray(arr, index + 1);
    }

    public static boolean isSorted(int[] arr, int index) {
        if (index == arr.length - 1) return true;
        return arr[index] <= arr[index + 1] && isSorted(arr, index + 1);
    }

    public static int recursiveMin(int[] arr, int index) {
        if (index == arr.length - 1) return arr[index];
        int minRest = recursiveMin(arr, index + 1);
        return arr[index] < minRest ? arr[index] : minRest;
    }

    public static int recursiveMax(int[] arr, int index) {
        if (index == arr.length - 1) return arr[index];
        int maxRest = recursiveMax(arr, index + 1);
        return arr[index] > maxRest ? arr[index] : maxRest;
    }

    public static void main(String[] args) {
        int[] arr1 = {2, 4, 6, 8};
        int[] arr2 = {3, 5, 7, 9};

        System.out.println("Factorial of 5: " + factorial(5));
        System.out.println("Fibonacci at position 6: " + fibonacci(6));
        System.out.println("Sum of array {2,4,6,8}: " + sumArray(arr1, 0));
        System.out.println("Is array {3,5,7,9} sorted? " + isSorted(arr2, 0));
        System.out.println("Min of array {2,4,6,8}: " + recursiveMin(arr1, 0));
        System.out.println("Max of array {2,4,6,8}: " + recursiveMax(arr1, 0));

        System.out.println("\n--- Notes ---");
        System.out.println("Factorial: Base n=0, Recursive n*factorial(n-1)");
        System.out.println("Fibonacci: Base n=0 or 1, Recursive fib(n-1)+fib(n-2)");
        System.out.println("Sum of array: Base index==arr.length, Recursive arr[index]+sumArray(index+1)");
        System.out.println("isSorted: Base index==arr.length-1, Recursive arr[index]<=arr[index+1] && isSorted(index+1)");
        System.out.println("Min/Max: Base index==arr.length-1, Recursive compare with rest");
    }
}

