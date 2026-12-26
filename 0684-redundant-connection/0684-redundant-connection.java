class Solution {
    public int[] findRedundantConnection(int[][] edges) {

        int n = edges.length;

        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

        for(int i = 0; i <= n; i++){
            graph.add(new ArrayList<>());
        }

        for(int i = 0; i < n; i++){

            int u = edges[i][0];
            int v = edges[i][1];

            boolean[] visited = new boolean[n + 1];

            if(dfs(graph, u, v, visited)){
                return new int[]{u, v};
            }

            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        return new int[]{-1, -1};
    }

    public boolean dfs(ArrayList<ArrayList<Integer>> graph, int curr, int target, boolean[] visited){

        if(curr == target){
            return true;
        }

        visited[curr] = true;

        for(int neighbour : graph.get(curr)){

            if(!visited[neighbour]){

                if(dfs(graph, neighbour, target, visited)){
                    return true;
                }
            }
        }

        return false;
    }
}