class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer>map=new HashMap<>();
        //Step 1"Cpunt thr frequency of each string 
        for(String s:arr){
            map.put(s,map.getOrDefault(s,0)+1);
        }
        // Step 2: Find the kth distinct string
        for (String s : arr) {
            if (map.get(s) == 1) {
                k--;

                if (k == 0) {
                    return s;
                }
            }
        }
        return "";
    }
}