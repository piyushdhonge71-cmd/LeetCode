class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {

        // Create adjacency list (u -> {v, wt})
        List<List<int[]>> graph = new ArrayList<>();

        for(int i = 0; i < n; i++){
            graph.add(new ArrayList<>());
        }

        for(int[] edge : flights){
            int u = edge[0];
            int v = edge[1];
            int wt = edge[2];

            graph.get(u).add(new int[]{v, wt});
        }

        // Queue: {node, {cost, stops}}
        Queue<int[]> q = new LinkedList<>();

        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);

        dist[src] = 0;

        q.offer(new int[]{src, 0, -1});

        while(!q.isEmpty()){

            int[] val = q.remove();

            int u = val[0];
            int cost = val[1];
            int stops = val[2];

            for(int[] edge : graph.get(u)){

                int v = edge[0];
                int wt = edge[1];

                if(dist[v] > cost + wt && stops + 1 <= k){

                    dist[v] = cost + wt;

                    q.add(new int[]{v, dist[v], stops + 1});
                }
            }
        }

        if(dist[dst] == Integer.MAX_VALUE){
            return -1;
        }

        return dist[dst];
    }
}