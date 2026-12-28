class Solution {
    public void setZeroes(int[][] matrix) {
        int m=matrix.length;
        int n=matrix[0].length;

        boolean firstRowZero=false;
        boolean firstColZero=false;

        //check whether first row contains zero
        for(int j=0;j<n;j++){
            if(matrix[0][j]==0){
                firstRowZero=true;
                break;
            }
        }
        //check whether first col contains zero
        for(int i=0;i<m;i++){
            if(matrix[i][0]==0){
                firstColZero=true;
                break;
            }
        }
        //mark rows and cols using first row/col
        for(int i=1;i<m;i++){
            for(int j=1;j<n;j++){
                if(matrix[i][j]==0){
                    matrix[i][0]=0;
                    matrix[0][j]=0;
                }
            }
        }
        //set marked rows to zero
        for(int i=1;i<m;i++){
            if(matrix[i][0]==0){
                for(int j=1;j<n;j++){
                    matrix[i][j]=0;
                }
            }
        }
        //set marked col to zero
        for(int j=1;j<n;j++){
            if(matrix[0][j]==0){
                for(int i=1;i<m;i++){
                    matrix[i][j]=0;
                }
            }
        }
        //handle first row
        if(firstRowZero){
            for(int j=0;j<n;j++){
                matrix[0][j]=0;
            }
        }
        //handle first col
        if(firstColZero){
            for(int i=0;i<m;i++){
                matrix[i][0]=0;
            }
        }
    }
}
