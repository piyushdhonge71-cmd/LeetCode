class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {

        // Create adjacency list
        List<List<int[]>> adj = new ArrayList<>();

        for(int i = 0; i <= n; i++){
            adj.add(new ArrayList<>());
        }

        for(int[] edge : times){
            adj.get(edge[0]).add(new int[]{edge[1], edge[2]});
        }

        // Distance array
        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);

        dist[k] = 0;

        // Min Heap: {node, distance}
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));

        pq.offer(new int[]{k, 0});

        // Dijkstra's Algorithm
        while(!pq.isEmpty()){

            int[] curr = pq.poll();

            int u = curr[0];
            int distance = curr[1];

            // Skip outdated entries
            if(distance > dist[u]){
                continue;
            }

            for(int[] neighbour : adj.get(u)){

                int v = neighbour[0];
                int weight = neighbour[1];

                if(dist[u] + weight < dist[v]){

                    dist[v] = dist[u] + weight;

                    pq.offer(new int[]{v, dist[v]});
                }
            }
        }

        // Find maximum distance
        int ans = 0;

        for(int i = 1; i <= n; i++){

            if(dist[i] == Integer.MAX_VALUE){
                return -1;
            }

            ans = Math.max(ans, dist[i]);
        }

        return ans;
    }
}