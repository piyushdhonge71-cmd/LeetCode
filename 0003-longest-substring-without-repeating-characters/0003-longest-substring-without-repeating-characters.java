class Solution {
    public int lengthOfLongestSubstring(String s) {

        HashSet<Character> set = new HashSet<>();
        
        int left = 0;
        int maxLen = 0;

        for(int right = 0; right < s.length(); right++){
            char element = s.charAt(right);

            while(set.contains(element)){   // removing the duplicate elements
                set.remove(s.charAt(left));
                left++;
            }

            set.add(element);
            maxLen = Math.max(maxLen, right-left+1);
        }
        return maxLen;
    }
}