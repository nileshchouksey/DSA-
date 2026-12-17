class Solution {
    public void rotate(int[][] matrix) 
    {
        //step:1 Transpose
        for(int row=0;row<matrix.length;row++)
        {
            for(int col=row+1;col<matrix.length;col++)
            {
                int temp=matrix[row][col];
                matrix[row][col]=matrix[col][row];
                matrix[col][row]=temp;
            }
        }

        //Step 2 Rotate row

        for(int row=0;row<matrix.length;row++)
        {
            int startcol=0;
            int endcol=matrix.length-1;

            while(startcol<=endcol)
            {
                int temp=matrix[row][startcol];
                matrix[row][startcol]=matrix[row][endcol];
                matrix[row][endcol]=temp;

                startcol++;
                endcol--;
            }
        }

    }
}