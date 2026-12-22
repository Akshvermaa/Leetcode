//T.C : O(n)
//S.C : O(1)
class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        // Count frequency of each character
        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        // Sort them in ascending order
        Arrays.sort(freq);

        // Keep the last k most frequent characters, delete all the rest
        int deletions = 0;
        for (int i = 0; i < 26 - k; i++) {
            deletions += freq[i];
        }

        return deletions;
    }
}