
import java.util.Arrays;

public class bubblesort {
    public static void main(String[] args) {
        int [] array = {1,3,2,4,5};
        BubbleSorting(array); 
       System.out.println(Arrays.toString(array)); 
    }
    static void BubbleSorting(int [] arr){
        boolean cond;
        int len = arr.length;
        for(int i = 0; i < len-1;i++ ){
            cond = false;
            for(int j = 0; j < len-i-1; j++){
                if(arr[j] > arr[j+1] ) {
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
            if(!cond){
                break;
            }
        }
    }
    
}
