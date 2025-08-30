//package SearchAlgos;

import java.util.Arrays;

public class BSin2D {
    public static void main(String[] args) {
        int [] [] arra = {{1,2,8,9,7},{5,7,85,2,5},{6,85,95,25,4},{25,43,62,85,95}};
        int [] ans = Search(arra, 0);
        System.out.println(Arrays.toString(ans));
    }

    static int [] Search(int [][] arra, int target){
        for(int i = 0; i< arra.length; i++) {
            for(int j = 0; j< arra[i].length; j++) {
            if(target == arra[i][j]) {
                return new int[] {i,j};
            }
        }
        }
        return new int[] {-1,-1};
    }
}
