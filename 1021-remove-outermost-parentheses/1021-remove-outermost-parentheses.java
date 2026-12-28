class Solution {
    public String removeOuterParentheses(String s) {
        
        int count = 0;
        String str ="";

        for(int i=0; i<s.length(); i++){
            
            char ch = s.charAt(i);
            if(ch == '('){
                count++;
                if(count > 1){
                    str += ch;
                }
            }
            else{
                count--;
                if(count != 0){
                    str += ch;
                }
            }
        }
        return str;
    }
}