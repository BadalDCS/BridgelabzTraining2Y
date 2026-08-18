/*
 * DSA Practice Sheet - Time & Space Complexity Implementations
 */
public class DSASheetSolutions {

    // ==========================================
    // Problem TC-1 & SC-1: Linear Search
    // Time Complexity: Best: O(1), Worst: O(N), Avg: O(N)
    // Space Complexity (Auxiliary): O(1)
    // ==========================================
    public static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }

    // ==========================================
    // Problem TC-2 & SC-2: Iterative Binary Search
    // Time Complexity: Best: O(1), Worst/Avg: O(log N)
    // Space Complexity (Auxiliary): O(1)
    // ==========================================
    public static int binarySearch(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    // ==========================================
    // Problem TC-3 & SC-3: Merge Sort
    // Time Complexity: Best/Avg/Worst: O(N log N)
    // Space Complexity (Auxiliary): O(N) for temp merge buffers
    // ==========================================
    public static void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;

            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    private static void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] L = new int[n1];
        int[] R = new int[n2];

        for (int i = 0; i < n1; ++i) L[i] = arr[left + i];
        for (int j = 0; j < n2; ++j) R[j] = arr[mid + 1 + j];

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                arr[k++] = L[i++];
            } else {
                arr[k++] = R[j++];
            }
        }

        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    public static void main(String[] args) {
        int[] sample = {8, 61, 2, 3, 4, 0};
        int[] sortedSample = {0, 2, 3, 4, 8, 61};

        System.out.println("Linear Search for 8 (Best): index " + linearSearch(sample, 8));
        System.out.println("Linear Search for 0 (Worst): index " + linearSearch(sample, 0));
        System.out.println("Binary Search for 4: index " + binarySearch(sortedSample, 4));

        mergeSort(sample, 0, sample.length - 1);
        System.out.print("Merge Sorted: ");
        for (int val : sample) System.out.print(val + " ");
        System.out.println();
    }
}