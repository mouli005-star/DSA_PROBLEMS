import java.util.Arrays;

public class rowwisesorted {
    public static void main(String[] args) {
        int [] [] array = {{10,20,30,40},{15,25,35,45},{25,35,45,55},{35,45,55,65}};
         int [] ans = SearchRowise(array, 45);
         System.out.println(Arrays.toString(ans));
    }
    static  int [] SearchRowise(int [] [] arr, int target) {
        int row = 0;
        int clm = arr.length - 1;
        while(row < arr.length && clm >=0){
            if(target == arr[row][clm]){
                return new int[]{row,clm};
            }
            if(target > arr[row][clm]){
                row++;
            }else{
                clm--;
            }
        }
        return new int[]{-1,-1};
    }
}
