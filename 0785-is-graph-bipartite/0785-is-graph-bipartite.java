class Solution {
    public boolean isBipartite(int[][] graph) {

        boolean[] vis = new boolean[graph.length];

        // Color array to store the color of each node
        // -1 means the node is not colored yet
        int[] color = new int[graph.length];

        for(int i=0; i<color.length; i++){
            color[i] = -1;
        }

        // Traverse all nodes because the graph may be disconnected
        for(int i=0; i<color.length; i++){
            if(!vis[i]){

                // Start coloring the current component with color 0
                // If DFS returns false, the graph is not bipartite
                if(!dfs(i,0, vis, color, graph)){
                    return false;
                }
            }
        }
        
        return true;
    }

    public boolean dfs(int curr, int col,  boolean[] vis, int[] color , int[][] graph){

        vis[curr] = true;

        // Assign the given color to the current node
        color[curr] = col;

        // Traverse all adjacent nodes
        for(int neighbour : graph[curr]){
            if(!vis[neighbour]){

                // Assign the opposite color to the neighbour
                // 0 becomes 1 and 1 becomes 0
                if(!dfs(neighbour, 1-col, vis, color, graph)){
                    return false;
                }
            }
            // If the neighbour is already visited
            // Check whether both adjacent nodes have the same color
            else if(color[neighbour] == color[curr]){
                return false;
            }
        }
        
        // All neighbours satisfy the bipartite condition
        return true;
    }
}