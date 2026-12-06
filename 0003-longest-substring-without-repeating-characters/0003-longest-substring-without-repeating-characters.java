class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> window= new HashSet<>();
        int left=0;
        int maxl=0;
        for(int right=0;right<s.length();right++){
            char curr= s.charAt(right);
            while(window.contains(curr)){
                window.remove(s.charAt(left));
                left++;
            }
            window.add(curr);
            maxl= Math.max(maxl, right-left+1);
        }
        return maxl;
    }
}