
import java.util.Arrays;

public class bubble {
    public static void main(String[] args) {
        int [] arr = {25,8,62,9,56,2,56,85};
        buble(arr, arr.length -1, 0);
        System.out.println(Arrays.toString(arr));
        
    }
    static void buble(int [] arra, int r, int c){
        if(r == 0){
            return;
        }
        if(r > c){
            if(arra[c] > arra[c+1]){
                int temp = arra[c];
                arra[c] = arra[c+1];
                arra[c+1] = temp;
            }
            buble(arra, r, c+1);
        }else {
            buble(arra, r-1, 0);
        }
    }
}
