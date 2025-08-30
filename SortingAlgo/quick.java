
import java.util.Arrays;

public class quick {
    public static void main(String[] args) {
        int [] nums = {2,5,3,6,7,9,10};
        System.out.println(Arrays.toString(sorting(nums, nums.length-1, 0)));
        
    }
    static int [] sorting(int [] arra, int high, int low){
        if (low >= high) {
            return arra;
            
        }
        int s = low;
        int e = high;
        int p = s + (e - s)/2;
        while (s<e){
            
            while(arra[s] < arra[p]){
                s++;
            }
            while(arra[e]  >arra[p]){
                e--;
            }
            swap(arra,s,e);
            s++;
        e--;
        }
        sorting(arra, s, high);
        return sorting(arra, low, e);

    }
    static void swap(int [] arr, int s , int e){
       if (s<=e) {int temp = arr[s];
        arr[s] = arr[e];
        arr[e] = temp;
        }
        
    }
}
