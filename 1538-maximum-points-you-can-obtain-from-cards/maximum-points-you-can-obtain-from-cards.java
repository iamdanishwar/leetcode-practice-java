class Solution {
    public int maxScore(int[] cardPoints, int k) {
        
        int n = cardPoints.length;
        int res = 0;
        int maxRes = 0;
        int i = 0;
        int j = k - 1;
        int sum = 0;

        if (k == n) {
            for (int h = 0; h < n; h++) {
                sum = sum + cardPoints[h];
            }
            return sum;
        }

        res = sumOfArr(cardPoints, i, j);
        maxRes = res;

        for (int step = 0; step < k; step++) {
            i = (i - 1 + n) % n;
            res = res - cardPoints[j] + cardPoints[i];
            j = (j - 1 + n) % n;

            maxRes = Math.max(res, maxRes);
        }

        return maxRes;
    }

    public int sumOfArr(int[] array, int start, int end) {
        int sum = 0;
        for (int k = start; k <= end; k++) {
            sum += array[k];
        }
        return sum;
    }
}
