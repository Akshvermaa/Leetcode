class Solution {
    public long appealSum(String s) {
        int n=s.length();
        int[] lastSeen = new int[26];
        java.util.Arrays.fill(lastSeen, -1);

        long total = 0;
        long appeal = 0;

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            int index = ch - 'a';

            appeal += i - lastSeen[index];

            total += appeal;

            lastSeen[index] = i;
        }
        return total;
    }
}