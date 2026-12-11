class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();

        int[] left = new int[n];
        int[] right = new int[n];

        int j = 0;

        for (int i = 0; i < n; i++) {
            while (j < m && s.charAt(i) != t.charAt(j))
                j++;

            left[i] = j;
            j++;
        }

        if (n == 0 || left[n - 1] < m)
            return true;

        j = m - 1;

        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && s.charAt(i) != t.charAt(j))
                j--;

            right[i] = j;
            j--;
        }

        for (int i = 0; i < n; i++) {
            int l = (i == 0) ? -1 : left[i - 1];
            int r = (i == n - 1) ? m : right[i + 1];

            if (r - l >= 2)
                return true;
        }

        return false;
    }
}