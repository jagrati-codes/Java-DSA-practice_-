package LeetcodeQs;

public class Q74searchA2Dmatrix {
    //In this question a 2D matrix is given and we have to tell whether the target is present in the matrix or not
    public boolean searchMatrix(int[][] matrix, int target) {
       int row=matrix.length;
       int col=matrix[0].length;

       int st=0;
       int end=(row*col)-1;

       while(st<=end){
        int mid=st+(end-st)/2;
        
        if(matrix[mid/col][mid%col]==target){
            return true;
        }
        else if(matrix[mid/col][mid%col]>target){
            end=mid-1;
        }
        else{
            st=mid+1;
        }
       }

       return false;
    } 
}
