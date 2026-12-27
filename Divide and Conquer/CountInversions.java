/**
 * 701226. Count Inversions
 * Difficulty: Medium | Tags: Arrays, Divide and Conquer, Sorting
 * https://www.geeksforgeeks.org/problems/inversion-of-array-1587115620/1
 *
 * Pattern: Merge Sort (Divide and Conquer)
 *
 * Key insight: While merging two sorted halves, a right-half element smaller than arr[left] forms
 * an inversion with every remaining element of the left half, so add mid - left + 1 at once. Sorted
 * halves let each cross-inversion be counted in O(1).
 *
 * Time Complexity: O(N log N) - Each of the log N merge levels processes all N elements once
 *
 * Space Complexity: O(N) - Temporary merge buffer of up to N elements plus O(log N) stack
 *
 * Edge Cases Handled: empty/single-element array (low >= high base case), duplicate elements (<=
 * keeps equal values out of the count), already-sorted input (0), reverse-sorted input; assumes
 * non-null input
 */
class CountInversions {
    public int inversionCount(int arr[]) {
        return divide(arr, 0, arr.length - 1);
    }

    private int divide(int[] arr, int low, int high) {
        if (low >= high) {
            return 0;
        }

        int inversions = 0;

        int mid = low + (high - low) / 2;

        inversions += divide(arr, low, mid);
        inversions += divide(arr, mid + 1, high);

        inversions += merge(arr, low, mid, high);

        return inversions;
    }

    private int merge(int[] arr, int low, int mid, int high) {
        int[] merged = new int[high - low + 1];
        int inversions = 0;
        int left = low;
        int right = mid + 1;
        int in = 0;

        while (left <= mid && right <= high) {
            if (arr[left] <= arr[right]) {
                merged[in++] = arr[left++];
            } else {
                inversions += mid - left + 1;
                merged[in++] = arr[right++];
            }
        }

        while (left <= mid) {
            merged[in++] = arr[left++];
        }

        while (right <= high) {
            merged[in++] = arr[right++];
        }

        for (int i = 0; i < merged.length; i++) {
            arr[low++] = merged[i];
        }

        return inversions;
    }
}
