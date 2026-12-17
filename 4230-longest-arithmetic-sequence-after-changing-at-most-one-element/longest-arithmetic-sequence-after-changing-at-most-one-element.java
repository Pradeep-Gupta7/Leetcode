class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        left[1] = 2;
        for (int i = 2; i < n; i++) {
            left[i] = nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]
                    ? left[i - 1] + 1 : 2;
        }

        right[n - 1] = 1;
        right[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            right[i] = nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]
                    ? right[i + 1] + 1 : 2;
        }

        int best = 0;

        // Case 1: extend a run by one element
        for (int i = 0; i < n; i++) {
            best = Math.max(best, Math.min(n, left[i] + 1));
        }

        // Case 2: replace nums[i] to join both sides
        for (int i = 1; i < n - 1; i++) {
            int gap = nums[i + 1] - nums[i - 1];
            if (gap % 2 != 0) continue;
            int d = gap / 2;

            int l = (i >= 2 && nums[i - 1] - nums[i - 2] == d) ? left[i - 1] : 1;
            int r = (i + 2 < n && nums[i + 2] - nums[i + 1] == d) ? right[i + 1] : 1;

            best = Math.max(best, l + 1 + r);
        }

        return best;
    }
}