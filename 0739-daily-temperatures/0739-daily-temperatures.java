class Solution {
    public int[] dailyTemperatures(int[] temperatures) {

        Stack<Integer> s = new Stack<>();     // Stack stores indices of temperatures

        int n = temperatures.length;
        int[] ans = new int[n];
        
        for(int i=n-1; i>=0; i--){

            // Remove indices having smaller or equal temperatures
            while(!s.isEmpty() && temperatures[s.peek()] <= temperatures[i]){
                s.pop();
            }

            if(s.isEmpty()){         // No warmer temperature exists
                ans[i] = 0;
            }
            else{
                ans[i] = s.peek() - i;     // Calculate the difference between indices
            }
            
            s.push(i);          // Push current index into stack
        }
        return ans;
    }
}