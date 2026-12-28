class Solution {
    public int lengthOfLongestSubstring(String s) {
        int res = 0;
        Set<Character> mp = new HashSet<>();
        int l = 0;
        int r = 0;
        int n = s.length();
        int substrLen = 0;
        while (l < n && r < n) {
            if (mp.contains(s.charAt(r))) {
                mp.remove(s.charAt(l));
                l++;
                substrLen = r - l + 1;
                res = Math.max(res, substrLen);
            } else {
                substrLen = r - l + 1;
                res = Math.max(res, substrLen);
                mp.add(s.charAt(r));
                r++;
            }
        }
        return res;
    }
}
