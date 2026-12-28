class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        if(strs == null || strs.length == 0){
            return new ArrayList<>();
        }
        
        HashMap<String, List<String>> map = new HashMap<>();

        for(String str : strs){
            String strCode = stringCode(str);

            if(map.containsKey(strCode)){
                map.get(strCode).add(str);
            }
            else{
                ArrayList<String> list = new ArrayList<>();
                list.add(str);
                map.put(strCode, list);
            }
        }
        
        return new ArrayList<>(map.values());
    }

    public String stringCode(String str){
        
        int[] code = new int[26];

        for(char ch : str.toCharArray()){
            code[ch - 'a']++;
        }

        StringBuilder sb = new StringBuilder();

        char ch = 'a';

        for(int i : code){
            sb.append(ch);
            sb.append(i);
            ch++;
        }
        
        return sb.toString();
    }
}