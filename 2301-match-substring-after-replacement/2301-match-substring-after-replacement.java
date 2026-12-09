class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        //Store all possible replacements
        boolean[][]canReplace=new boolean[128][128];
         for (char[] m : mappings) {
            canReplace[m[0]][m[1]] = true;
        }

        int n = s.length();
        int m = sub.length();

        // Check every possible substring of s
        for (int i = 0; i <= n - m; i++) {

            boolean match = true;

            for (int j = 0; j < m; j++) {

                char a = sub.charAt(j);
                char b = s.charAt(i + j);

                // Characters must match or be replaceable
                if (a != b && !canReplace[a][b]) {
                    match = false;
                    break;
                }
            }

            if (match) {
                return true;
            }
        }

        return false;
    }
}