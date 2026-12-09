package LeetcodeQs;

public class Q48rotateImage {
    //In this ques we have to rotate clockwise (90 degree) the image(2D matrix) in-place

      public void rotate(int[][] matrix) {
        int n=matrix.length;
        for(int row=0;row<n;row++){
            for(int col=row+1;col<n;col++){
                int temp=matrix[row][col];
                matrix[row][col]=matrix[col][row];
                matrix[col][row]=temp;   
            }
        }
        for(int row=0;row<n;row++){
         for(int col=0;col<n/2;col++){
            int temp2= matrix[row][col];
            matrix[row][col]=matrix[row][n-1-col];
            matrix[row][n-1-col]=temp2;
         }}
       System.out.println(matrix); 
    }
}
