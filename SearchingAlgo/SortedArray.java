
import java.util.Arrays;



public class SortedArray {
    public static void main(String[] args) {
        int [] [] twoarray = {{1,2,3,4},
                               {5,6,7,8},
                               {9,10,11,12},
                                {13,14,15,16}};
        int [] ans = Search(twoarray, 5);
        System.out.println(Arrays.toString(ans));                       

        
    }
    static int []  Binarysearch(int [] [] matrix,int srow, int cstart, int cend,int Target){

        while(cstart <= cend){

            int cmid = cstart + (cend-cstart)/2;
            if(matrix[srow][cmid] == Target){
                return new int[] {srow,cmid};
            }
            if(matrix[srow][cmid] > Target){
                cend = cmid-1;
            }else{
                cstart = cmid +1;
            }
        }
        return  new int[]{-1,-1};
    }   
    static int [] Search(int [] [] matrix, int target){
        int rows = matrix.length;
        int columns = matrix[0].length;
       int rstart  = 0;
       int rend = rows-1;
       int cmid = columns/2;
       while(rstart < rend-1){
        int rmid = rstart + (rend-rstart)/2;
        if(matrix[rmid] [cmid] == target) {
            return new int[] {rmid,cmid};
        }
        if(matrix[rmid] [cmid] > target){
            rend = rmid;

        }if(matrix[rmid] [cmid] < target){

            rstart = rmid;
        }
    }
        if(matrix[rstart][cmid] == target) {
            return new int[] {rstart,cmid};
        }
        if(rstart + 1 < rows && matrix[rstart+1][cmid] == target) {
            return new int[] {rstart+1,cmid};
        }
        if(matrix[rstart][cmid-1] >= target) {
            return Binarysearch(matrix, rstart, 0, cmid-1, target);
        }
        if(matrix[rstart+1][cmid-1] >= target) {
            return Binarysearch(matrix, rstart+1, 0, cmid-1, target);
        }if(matrix[rstart][cmid+1] <= target){
            return Binarysearch(matrix, rstart, cmid+1, columns-1, target);

        }else{
            return Binarysearch(matrix, rstart+1, cmid+1, columns-1, target);
        }

       




    }
}

