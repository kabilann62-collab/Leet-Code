class Solution {
    public int[] findDegrees(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int [] an = new int[m];
        for(int i=0;i<m;i++){
            int c =0;
            for(int j=0;j<n;j++){
                if(matrix[i][j]==1){
                    c++;
                }
            }
            an[i]=c;

        }
        return an;
    }
}