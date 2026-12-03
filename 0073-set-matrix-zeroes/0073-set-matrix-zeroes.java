class Solution {
    public void setZeroes(int[][] matrix) {

        //Here the constraint includes Integer.MIN_VALUE so you cannot mark the visited r and c
        //Also you can make a single 2D visited array but space - O(rc), below is O(r+c)
        boolean zeroCol[] = new boolean[matrix[0].length];
        boolean zeroRow[] = new boolean[matrix.length];
        for(int r=0;r<matrix.length;r++){
            for(int c=0;c<matrix[0].length;c++){
                if(matrix[r][c] == 0){
                    zeroCol[c] = true;
                    zeroRow[r] = true;
                }
            }
        }

        //Make the visited rows and cols 0
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                if(zeroRow[i] == true || zeroCol[j] == true){
                    matrix[i][j] = 0;
                }
            }
        }
    }
}
//Time- O(rc)
//Space- O(r+c)
