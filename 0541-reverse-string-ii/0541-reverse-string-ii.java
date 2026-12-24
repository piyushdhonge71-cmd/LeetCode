class Solution {
    public String reverseStr(String s, int k) {

        // Convert String into a character array because String is immutable in Java
        char[] ch = s.toCharArray();

       // Move to the next group of 2k characters
        for(int i=0; i<s.length(); i+=2*k){

            int st=i;
            int e = Math.min(i+k-1, ch.length-1);       // Math.min() prevents going outside the array

            // Reverse the first k characters using two pointers
            while(st < e){
                char temp = ch[st];
                ch[st] = ch[e];
                ch[e] = temp;
                st++;
                e--;
            }
            
        }
        
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<ch.length; i++){
            sb.append(ch[i]);
        }
        return sb.toString();
    }
}