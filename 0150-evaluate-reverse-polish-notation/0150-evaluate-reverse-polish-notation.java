class Solution {
    public int evalRPN(String[] tokens) {
        
        Stack<Integer> s = new Stack<>();

        for(int i=0; i<tokens.length; i++){
            String ch = tokens[i];

            if(ch.equals("+")){
                int x = s.pop();
                int y = s.pop();
                int z = y + x;
                s.push(z);
            }
            else if(ch.equals("-")){
                int x = s.pop();
                int y = s.pop();
                int z = y - x;
                s.push(z);
            }
            else if(ch.equals("*")){
                int x = s.pop();
                int y = s.pop();
                int z = y * x;
                s.push(z);
            }
            else if(ch.equals("/")){
                int x = s.pop();
                int y = s.pop();
                int z = y / x;
                s.push(z);
            }
            else{
                s.push(Integer.parseInt(ch));
            }
        }
        return s.pop();
    }
}