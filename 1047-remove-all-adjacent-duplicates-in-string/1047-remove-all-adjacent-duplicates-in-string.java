class Solution {
    public String removeDuplicates(String s) {
        Stack<Character> stack = new Stack<>();

        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);

            if(!stack.isEmpty() && stack.peek().equals(ch)){
                stack.pop();
            }
            else{
                stack.push(ch);
            }
        }
        StringBuilder str = new StringBuilder();
        for(char c : stack){
            str.append(c);
        }
        return str.toString();
    }
}