class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {

        HashMap<Character, Integer> map1 = new HashMap<>();
        HashMap<Character, Integer> map2 = new HashMap<>();

         // Store the frequency of each character of ransomNote in map1
        for(int i=0; i<ransomNote.length(); i++){
            map1.put(ransomNote.charAt(i), map1.getOrDefault(ransomNote.charAt(i), 0)+1);
        }

        // Store the frequency of each character of magazine in map2
        for(int i=0; i<magazine.length(); i++){
            map2.put(magazine.charAt(i), map2.getOrDefault(magazine.charAt(i), 0)+1);
        }

        // Iterate through each key in map1 of ransomNote
        for(char key : map1.keySet()){

            if(map2.containsKey(key)){          // Check whether the character exists in magazine

                if(map1.get(key) > map2.get(key)){     // Check whether magazine has enough occurrences
                    return false;
                }
            }
            else{
                return false;         // Character does not exist in magazine
            }
        }

        return true;
    }
}