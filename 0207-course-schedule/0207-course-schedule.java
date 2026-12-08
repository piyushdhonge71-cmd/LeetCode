class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {

        boolean[] visited = new boolean[numCourses];
        boolean[] recPath = new boolean[numCourses];

        // Check every course
        for (int i = 0; i < numCourses; i++) {

            if (!visited[i]) {
                if (isCycleDFS(i, visited, recPath, prerequisites)) {
                    return false;
                }
            }
        }

        return true;
    }

    public boolean isCycleDFS(int src, boolean[] visited, boolean[] recPath, int[][] prerequisites) {

        visited[src] = true;
        recPath[src] = true;

        // Check all prerequisites
        for (int i = 0; i < prerequisites.length; i++) {

            int v = prerequisites[i][0];
            int u = prerequisites[i][1];
            
            if (u == src) {        // Check edges starting from src

                if (!visited[v]) {
                    if (isCycleDFS(v, visited, recPath, prerequisites)) {
                        return true;
                    }
                }
               
                else if (recPath[v]) {           // Cycle detected
                    return true; 
                }
            }
        }
        
        recPath[src] = false;      // Remove from recursion path

        return false;
    }
}