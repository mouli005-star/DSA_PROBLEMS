import java.util.Arrays;

public class recursivebubble {
    public static void main(String[] args) {
        int [] raa = {64, 34, 25, 12, 22, 11, 90};
        recursivebubble rb = new recursivebubble();
        int [] ans = rb.recusive(raa, raa.length);
        System.out.println(Arrays.toString(ans));
        
    }
    public int[] recusive(int [] arr, int i){
        if( i == 0){
            return arr;
        }
        int count = 0;
        for(int j = 0; j < i -1; j++){
            if(arr[j] > arr[j+1]){
                int temp = arr[j];
                arr[j] = arr[j+1];
                arr[j+1] = temp;}
                count++;
        
        }
        if(count == 0){
            return arr;
        }
        return recusive(arr, i-1);
    }
    
}
