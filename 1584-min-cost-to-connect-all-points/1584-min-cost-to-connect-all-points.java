class Solution {

    public int manhattanDistance(int[][] points, int p1, int p2){
        
        return Math.abs(points[p1][0] - points[p2][0]) + Math.abs(points[p1][1] - points[p2][1]);
    }

    public int minCostConnectPoints(int[][] points) {

        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> Integer.compare(a[0], b[0]));
        boolean[] mstSet = new boolean[points.length];

        pq.add(new int[]{0,0});

        int mstCost = 0;

        while(!pq.isEmpty()){

            int[] info = pq.remove();
            int wt = info[0];
            int node = info[1];

            if(mstSet[node]){
                continue;
            }

            mstSet[node] = true;
            mstCost += wt;
            
            for(int i=0; i<points.length; i++){
                
                if(!mstSet[i]){
                    int edgeWt = manhattanDistance(points, node, i);
                    pq.add(new int[]{edgeWt, i});
                    
                }
                
            }
        }

        return mstCost;
    }
}