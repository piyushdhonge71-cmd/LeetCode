class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
       dfs(image, sr, sc, color, image.length-1, image[0].length-1, image[sr][sc]);
        return image;
    }

    public static void dfs(int[][] image, int sr, int sc, int color, int r, int c, int orgcolor){
        if(sr < 0 || sr > r || sc < 0 || sc > c || image[sr][sc] == color || image[sr][sc] != orgcolor){
            return;
        }

        if(image[sr][sc] == orgcolor){
            image[sr][sc] = color;
        }
        dfs(image, sr-1, sc, color, r, c, orgcolor);
        dfs(image, sr+1, sc, color, r, c, orgcolor);
        dfs(image, sr, sc-1, color, r, c, orgcolor);
        dfs(image, sr, sc+1, color, r, c, orgcolor);

    }
}