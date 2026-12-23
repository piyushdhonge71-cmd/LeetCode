class Solution {
    public int myAtoi(String s) {
        long ans = 0;
        int sign = 1;
        int i = 0;

        // Step 1: Ignore leading spaces
        while(i < s.length() && s.charAt(i) == ' '){
            i++;
        }

        // Step 2: Check positive or negative sign
        if(i < s.length() && (s.charAt(i) == '+' || s.charAt(i) == '-')){
            if(s.charAt(i) == '-'){
                sign = -sign;
            }
            i++;
        }

        // Step 3: Read digits
        while(i < s.length() && Character.isDigit(s.charAt(i))){
            
            int digit = s.charAt(i) - '0';
            ans = ans * 10 + digit;
            i++;
            // Step 4: Handle overflow
            if(ans*sign > Integer.MAX_VALUE){
                return Integer.MAX_VALUE;
            }

            if(ans*sign < Integer.MIN_VALUE){
                return Integer.MIN_VALUE;
            }
        }
        // Step 5: Return final number
        return (int)(ans * sign);
    }
}