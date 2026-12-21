class Solution {
    public int hIndex(int[] citations) {
        int n = citations.length;
        int[] bucket = new int[n + 1];

        // Count how many papers have each citation count
        for (int citation : citations) {
            if (citation >= n) {
                bucket[n]++;
            } 
            else {
                bucket[citation]++;
            }
        }

        int papers = 0;

        // Traverse from highest possible H-index to lowest
        for (int i = n; i >= 0; i--) {
            papers += bucket[i];

            if (papers >= i) {
                return i;
            }
        }

        return 0;
    }
}