class Solution {
    public boolean isHappy(int n) {

        HashSet<Integer> set = new HashSet<>();

        if(n == 1){
            return true;
        }
        while(n != 1){
            
            if(set.contains(n)){
                return false;
            }
            set.add(n);

            int prod = 0;
            while(n > 0){
                int last = n % 10;
                prod = prod + (last * last);
                n = n / 10;
            }

            n = prod;
            if(n == 1){
                return true;
            }
        }
        return false;
    }
}