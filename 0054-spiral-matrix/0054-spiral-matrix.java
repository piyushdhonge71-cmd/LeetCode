class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {

        List<Integer> list = new ArrayList<>();
        int rowStart = 0;
        int rowEnd = matrix.length-1;
        int colStart = 0;
        int colEnd = matrix[0].length-1;

        while(rowStart <= rowEnd && colStart <= colEnd){
            
            //Left to Right: Traverse the top row.
            for(int i=colStart; i<=colEnd; i++){
                list.add(matrix[rowStart][i]);
            }
            rowStart++;

            //Top to Bottom: Traverse the right column.
            for(int i=rowStart; i<=rowEnd; i++){
                list.add(matrix[i][colEnd]);
            }
            colEnd--;

            //Right to Left: Traverse the bottom row.
            if(rowStart <= rowEnd){
                for(int i=colEnd; i>=colStart; i--){
                    list.add(matrix[rowEnd][i]);
                }
                rowEnd--;
            }

            //Bottom to Top: Traverse the left column.
            if(colStart <= colEnd){
                for(int i=rowEnd; i>=rowStart; i--){
                    list.add(matrix[i][colStart]);
                }
                colStart++;
            }
        }
        return list;
    }
}