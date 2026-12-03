class Solution {
    public void setZeroes(int[][] matrix) {

        int rows = matrix.length;
        int cols = matrix[0].length; 


        boolean[] column = new boolean[cols];
        boolean[] row = new boolean[rows];

        for (int i = 0; i < rows; i++){
            for (int j = 0; j < cols; j++){
                if(matrix[i][j] == 0){
                    column[j] = true;
                    row[i] = true;
                }
            }
        }

        for(int i = 0; i < cols;i++){
            if(column[i] == false){
                continue;
            }

            for(int j = 0; j < rows; j++){
                matrix[j][i] = 0;
            }
        }

        
        for(int i = 0; i < rows;i++){
            if(row[i] == false){
                continue;
            }

            for(int j = 0; j < cols; j++){
                matrix[i][j] = 0;
            }
        }        
    }
}
