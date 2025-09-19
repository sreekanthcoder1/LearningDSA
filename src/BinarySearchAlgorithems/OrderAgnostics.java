package BinarySearchAlgorithems;

public class OrderAgnostics {
    public static void main(String[] args) {
        // Descending array
        int[] arr1 = {100, 80, 60, 40, 20, 10};
        int target1 = 40;
        System.out.println(findOrderAgnostics(arr1, target1)); // Output: 3

        // Ascending array
        int[] arr2 = {10, 20, 30, 40, 50, 60};
        int target2 = 40;
        System.out.println(findOrderAgnostics(arr2, target2)); // Output: 3
    }

    static int findOrderAgnostics(int[] arr, int target) {
        int start = 0;
        int end = arr.length - 1;

        // Check whether array is ascending or descending
        boolean isAsc = arr[start] < arr[end];

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (arr[mid] == target) {
                return mid;
            }

            if (isAsc) { // ascending order
                if (target < arr[mid]) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            } else { // descending order
                if (target > arr[mid]) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            }
        }
        return -1; // not found
    }
}

