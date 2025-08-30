import java.util.Arrays;

public class sumtriangle {
    public static void main(String[] args) {
        int [] numbers = {1,2,3,4,5};
        recursivefunc(numbers);
        
    }
     static void recursivefunc(int[] nums){
        if(nums.length == 1){
            return;
        }
        int [] summ = new int[nums.length - 1];
        for(int i = 0; i<summ.length; i++){
            summ[i] = nums[i] + nums[i+1];
        }
        recursivefunc(summ);
        System.out.println(Arrays.toString(summ));
     }
}
