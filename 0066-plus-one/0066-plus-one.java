class Solution {
    public int[] plusOne(int[] digits) {

        for(int i=digits.length-1; i>=0; i--){

            if(digits[i] < 9){      
                digits[i]++;
                return digits;
            }

            digits[i] = 0;           // If the current digit is 9, make it 0 and continue...
        }

        int[] ans = new int[digits.length+1];     // If all digits were 9, create a new array
        ans[0] = 1;
        return ans;
    }
}