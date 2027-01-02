class Solution {
    void reverse(int[] nums, int start, int end) {
        while (start < end) {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }

    public void nextPermutation(int[] nums) {
        int idx = -1;
        int n = nums.length;

        // 1. Find the pivot
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] < nums[i + 1]) {
                idx = i;
                break;
            }
        }

        // 2. If fully descending, reverse the whole array
        if (idx == -1) {
            reverse(nums, 0, n - 1);
            return;
        }

        // 3. Reverse the suffix
        reverse(nums, idx + 1, n - 1);

        // 4. Find the first element larger than nums[idx], swap, and break
        for (int j = idx + 1; j < n; j++) {
            if (nums[idx] < nums[j]) {
                int temp = nums[idx];
                nums[idx] = nums[j];
                nums[j] = temp;
                break;
            }
        }
    }
}