public class BinarySearch {
    void binarySearch(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1; // Exclusive bounds fixed to inclusive last index
        boolean found = false;

        // Keep searching as long as the range hasn't collapsed
        while (low <= high) {
            int mid = (low + high) / 2; // Calculate mid inside the loop first

            if (target == arr[mid]) {
                System.out.println("Element " + arr[mid] + " in Index : " + mid);
                found = true;
                break; // Target found, exit the loop
            }
            else if (target > arr[mid]) {
                low = mid + 1; // Eliminate mid and everything to its left
            }
            else { // target < arr[mid]
                high = mid - 1; // Eliminate mid and everything to its right
            }
        }

        // If the loop finishes without changing 'found', the element is missing
        if (!found) {
            System.out.println("Element not in array");
        }
    }

    public static void main(String[] arg) {
        int[] arr = {1, 2, 3, 4, 5, 7, 8, 9, 22, 44};
        BinarySearch bs = new BinarySearch();

        bs.binarySearch(arr, 44); 
    }
}
