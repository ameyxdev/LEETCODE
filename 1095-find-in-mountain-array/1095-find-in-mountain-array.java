/**
 * // This is MountainArray's API interface.
 * // You should not implement it, or speculate about its implementation
 * interface MountainArray {
 *     public int get(int index);
 *     public int length();
 * }
 */

class Solution {

    public int findInMountainArray(int target, MountainArray mountainArr) {

        int n = mountainArr.length();

        // Step 1: Find peak index
        int peak = findPeak(mountainArr, n);

        // Step 2: Search in ascending part
        int left = binarySearch(mountainArr, target, 0, peak, true);

        if (left != -1) {
            return left;
        }

        // Step 3: Search in descending part
        return binarySearch(mountainArr, target, peak + 1, n - 1, false);
    }

    // Find peak element
    public int findPeak(MountainArray arr, int n) {

        int low = 0;
        int high = n - 1;

        while (low < high) {

            int mid = low + (high - low) / 2;

            if (arr.get(mid) < arr.get(mid + 1)) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        return low;
    }

    // Binary Search for ascending and descending arrays
    public int binarySearch(MountainArray arr, int target,
                            int low, int high, boolean ascending) {

        while (low <= high) {

            int mid = low + (high - low) / 2;

            int value = arr.get(mid);

            if (value == target) {
                return mid;
            }

            if (ascending) {

                if (value < target) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }

            } else {

                if (value > target) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }
        }

        return -1;
    }
}