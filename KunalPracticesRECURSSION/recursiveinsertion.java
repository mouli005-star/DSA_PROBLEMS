import java.util.Arrays;

public class recursiveinsertion {
    public static void main(String[] args) {
        int [] nums = {5,1,4,2,8};
        recurinser(nums, 0);
        System.out.println(Arrays.toString(nums));
    }
    static void recurinser(int [] array, int i){
        if (i == array.length-1){
            return;
        }
        int count = 0;
        for (int j = i; j >=0; j--){
            if(array[j] > array[j+1]){
                int temp = array[j];
                array[j] = array[j+1];
                array[j+1] = temp;
                
            }
            count++;
        }
        if (count == 0){
            return;
        }
        recurinser(array, i+1);
    }
    
}
