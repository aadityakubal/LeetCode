class Solution {
    public int longestKSubstr(String s, int k) {
        // code here
        int n = s.length();
        int low = 0;
        int minLen = -1;
        
        HashMap<Character, Integer> map = new HashMap<>();
        
        for (int high = 0; high < n; high++) {
            char hiring = s.charAt(high);
            map.put(hiring, map.getOrDefault(hiring, 0) + 1);
          
            //shrink window if more than unique k
            while (map.size() > k) {
                char firing = s.charAt(low);
                map.put(firing, map.get(firing) - 1);
                
                if (map.get(firing) == 0) {
                    map.remove(firing);
                }
                low++;
            }

            //if exactly k unique, update answer
            if (map.size() == k) {
                minLen = Math.max(minLen, high - low + 1);
            }
        }
        return minLen;
    }
}
