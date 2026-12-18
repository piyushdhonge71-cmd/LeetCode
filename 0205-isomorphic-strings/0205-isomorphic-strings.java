class Solution {
    public boolean isIsomorphic(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }
        HashMap<Character, Character> map = new HashMap<>();

        for(int i=0; i<s.length(); i++){

            char original = s.charAt(i);
            char replacement = t.charAt(i);

            if(!map.containsKey(original)){        // If the original character has no mapping yet

                // Check whether the replacement character is already mapped to another original character
                if(!map.containsValue(replacement)){ 
                    map.put(original, replacement);
                }
                else{
                    return false;            // Replacement character is already used
                }
            }
            else{
                char orgValue = map.get(original);      // Get the previously assigned replacement character
                if(orgValue != replacement){         // Check whether the existing mapping is consistent
                    return false;   
                }
            }
        }
        return true;
    }
}