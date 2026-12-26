class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        
        boolean[] vis = new boolean[numCourses];
        boolean[] recPath = new boolean[numCourses];

        Stack<Integer> stack = new Stack<>();

        // Traverse all courses because the graph may be disconnected
        for(int i=0; i<numCourses; i++){
            
            // If the neighbour is not visited, perform DFS
            if(!vis[i]){

                // If a cycle is detected, topological ordering is impossible
                if(topologicalSort(i, prerequisites, vis, recPath, stack)){
                    return new int[0];
                }
            }
        }

        int[] ans = new int[numCourses];

        // Pop courses from the stack to get the correct ordering
        for(int i=0; i<ans.length; i++){
            ans[i] = stack.pop();
        }

        return ans;
    }

    public boolean topologicalSort(int src, int[][] prerequisites, boolean[] vis, boolean[] recPath, Stack<Integer> stack){

        vis[src] = true;            // Mark the current course as visited

        recPath[src] = true;         // Add the current course to the recursion path

        // Traverse all prerequisite relationships
        for(int i=0; i<prerequisites.length; i++){
            
            int u = prerequisites[i][1];
            int v = prerequisites[i][0];

             // Process only edges starting from the current course
            if(u == src){

                if(!vis[v]){
                    if(topologicalSort(v, prerequisites, vis, recPath, stack)){
                        return true;
                    }
                }
                // a directed cycle exists
                else if(recPath[v]){
                    return true;
                }
            }
        }
        recPath[src] = false;       // Remove current course from the recursion path

        stack.push(src);            // Push after visiting all neighbours (postorder)

        return false;
    }
}