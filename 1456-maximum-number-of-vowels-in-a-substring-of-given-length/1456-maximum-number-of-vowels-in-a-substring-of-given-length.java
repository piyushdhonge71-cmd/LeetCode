class Solution {
    public int maxVowels(String s, int k) {
        
        int vowel = 0;
        int maxvowel = 0;
        for(int i=0; i<k; i++){
            char ch = s.charAt(i);
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
                vowel++;
            }
        }

        maxvowel = Math.max(maxvowel, vowel);

        for(int right=k; right<s.length(); right++){
            char l = s.charAt(right-k);
            char r = s.charAt(right);

            if(l == 'a' || l == 'e' || l == 'i' || l == 'o' || l == 'u'){
                vowel--;
             }

             if(r == 'a' || r == 'e' || r == 'i' || r == 'o' || r == 'u'){
                vowel++;
             }

            maxvowel = Math.max(maxvowel, vowel);
        }
        return maxvowel;
    }
}