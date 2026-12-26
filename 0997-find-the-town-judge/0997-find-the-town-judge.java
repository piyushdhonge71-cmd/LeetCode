class Solution {
    public int findJudge(int n, int[][] trust) {
        
        int[] outDegree = new int[n+1];
        int[] inDegree = new int[n+1];

        for(int i=0; i<trust.length; i++){
            outDegree[trust[i][0]]++;
            inDegree[trust[i][1]]++;
        }

        for(int i=1; i<outDegree.length; i++){
            if(outDegree[i] == 0 && inDegree[i] == n-1){
                return i;
            }
        }
        
        return -1;
    }
}