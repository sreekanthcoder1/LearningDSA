package BinarySearchAlgorithems;

public class OrderAgnostics1 {
    public static void main(String[] args) {
      //  int[] arr = {1, 2, 3, 4, 5, 6, 7, 8};
        int[]arr = {20,30,60,5,7,4,3,2};int target = 20;
      //  int target = 5;
        int ans = findOrderAgnostics(arr,target);
        System.out.println(ans);
    }

    static int findOrderAgnostics(int[] arr, int target) {
        int start = 0;
        int end = arr.length - 1;
        boolean isAss = arr[start] < arr[end];
        boolean isDsc = arr[start]>arr[end];

        if(!(isAss)|| isDsc){
            for (int i = 0; i <arr.length; i++) {
                if(arr[i]==target){
                    return i;
                }
                return -1;

            }
        }

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (arr[mid] == target) {
                return mid;
            }
            if (isAss) {
                if (target < arr[mid]) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            }
                else {
                if (target > arr[mid]) {
                    end = mid - 1;
                } else {
                    start = mid + 1;

                }
            }
        }
        return -1;
    }
}
