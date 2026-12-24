class Solution {
    public int strStr(String haystack, String needle) {

        if (needle.isEmpty()) {
            return 0;
        }

        // Check every possible starting position in haystack
        for (int j = 0; j <= haystack.length() - needle.length(); j++) {

            int ans = j;
            int count = 0;

            // Compare characters of needle with haystack
            for (int i = 0; i < needle.length(); i++) {

                if (haystack.charAt(j + i) == needle.charAt(i)) {
                    count++;
                } else {
                    break;       // Stop if characters do not match
                }

                // If all characters match, return starting index
                if (count == needle.length()) {
                    return ans;
                }
            }
        }

        // Needle not found
        return -1;
    }
}