

package BinarySearch;

public class BinarSearchCode {
    public static void main(String[] args) {

        int[] arr = {1, 3, 5, 7, 9, 11, 13, 15, 17, 19};
        int target = 17;
        int index = findBinarySearch(arr, target);
        if (index != -1) {
            System.out.println("Element found at index: " + index);
            System.out.println("Element: " + arr[index]);
        } else {
            System.out.println("Element not found");
        }
    }

    public static int findBinarySearch(int[] arr, int target) {

        int low = 0;
        int high = arr.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == target) return mid;
            else if (arr[mid] < target) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }
}

