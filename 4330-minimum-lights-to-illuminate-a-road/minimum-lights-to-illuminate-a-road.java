class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                diff[Math.max(0, i - v)]++;
                diff[Math.min(n - 1, i + v) + 1]--;
            }
        }

        int active = 0, gap = 0, bulbs = 0;
        for (int i = 0; i < n; i++) {
            active += diff[i];
            if (active == 0) {
                gap++;
            } else {
                bulbs += (gap + 2) / 3;
                gap = 0;
            }
        }

        return bulbs + (gap + 2) / 3; // trailing dark stretch
    }
}