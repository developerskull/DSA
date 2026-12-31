class Solution {
    public double findMedianSortedArrays(int[] A, int[] B) {

        if (A.length > B.length)
            return findMedianSortedArrays(B, A);

        int m = A.length;
        int n = B.length;

        int low = 0, high = m;

        while (low <= high) {

            int i = (low + high) / 2;
            int j = (m + n + 1) / 2 - i;

            int l1 = (i == 0) ? Integer.MIN_VALUE : A[i - 1];
            int l2 = (j == 0) ? Integer.MIN_VALUE : B[j - 1];

            int r1 = (i == m) ? Integer.MAX_VALUE : A[i];
            int r2 = (j == n) ? Integer.MAX_VALUE : B[j];

            if (l1 <= r2 && l2 <= r1) {

                if ((m + n) % 2 == 0)
                    return (Math.max(l1, l2) +
                            Math.min(r1, r2)) / 2.0;

                return Math.max(l1, l2);
            }

            if (l1 > r2)
                high = i - 1;
            else
                low = i + 1;
        }

        return 0.0;
    }
}