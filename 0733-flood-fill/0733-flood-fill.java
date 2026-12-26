class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {

        if(image[sr][sc] == color){
            return image;
        }
        
        modifiedImage(image, sr, sc, color, image[sr][sc]);
        return image;
    }
    public void modifiedImage(int[][] image, int r, int c, int newColor, int orgColor){

        if(r < 0 || c < 0 || r  >= image.length || c >= image[0].length){
            return;
        }

        if(image[r][c] != orgColor){
            return;
        }

        image[r][c] = newColor;

        modifiedImage(image, r-1, c, newColor, orgColor);
        modifiedImage(image, r, c+1, newColor, orgColor);
        modifiedImage(image, r+1, c, newColor, orgColor);
        modifiedImage(image, r, c-1, newColor, orgColor);
    }
}