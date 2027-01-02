package LeetcodeQs;

import java.util.Arrays;

public class Q2545sortTheStudentsByKthScore {
    //so basically in this question we have to sort the rows(students) of 2D array according to the their kth column(subjects)
    //in this solution i used comparator to sort accordingly

    public int[][] sortTheStudents(int[][] score, int k) {

      Arrays.sort(score, (a,b)->Integer.compare(b[k],a[k]));
        return score;

    }
}
 

