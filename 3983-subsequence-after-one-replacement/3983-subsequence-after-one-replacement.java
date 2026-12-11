//T.C : O(m+n)
//S.C : O(n)
class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        int[] leftFirstFreeIdx = new int[n];
        Arrays.fill(leftFirstFreeIdx, 100001);
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i))
                j++;

            if (j == m)
                break;

            leftFirstFreeIdx[i] = j + 1;
            j++;
        }

        int[] rightFirstFreeIdx = new int[n];
        Arrays.fill(rightFirstFreeIdx, -1);
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i))
                j--;

            if (j < 0)
                break;

            rightFirstFreeIdx[i] = j - 1;
            j--;
        }

        for (int i = 0; i < n; i++) {
            int leftFree = (i - 1 >= 0) ? leftFirstFreeIdx[i - 1] : 0;
            int rightFree = (i + 1 < n) ? rightFirstFreeIdx[i + 1] : m - 1;

            if (leftFree <= rightFree)
                return true;
        }

        return false;
    }
}
