class Solution {
    public int findJudge(int n, int[][] trust) {
        
        
        int[] Degree = new int[n+1];

        for(int i=0; i<trust.length; i++){
            Degree[trust[i][0]]--;
            Degree[trust[i][1]]++;
        }

        for(int i=1; i<Degree.length; i++){
            if(Degree[i] == n-1){
                return i;
            }
        }

        return -1;
    }
}