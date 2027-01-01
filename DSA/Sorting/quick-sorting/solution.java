class Solution {

    public int[] quickSort(int[] nums) {
        quickSortHelper(nums, 0, nums.length - 1);
        return nums;
    }

    public void quickSortHelper(int[] nums, int low, int high) {

        if (low < high) {

            int pivotIndex = partition(nums, low, high);

            // Sort left subarray
            quickSortHelper(nums, low, pivotIndex - 1);

            // Sort right subarray
            quickSortHelper(nums, pivotIndex + 1, high);
        }
    }

    public int partition(int[] nums, int low, int high) {

        int pivot = nums[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {

            if (nums[j] <= pivot) {
                i++;

                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
            }
        }

        // Place pivot at its correct position
        int temp = nums[i + 1];
        nums[i + 1] = nums[high];
        nums[high] = temp;

        return i + 1;
    }
}