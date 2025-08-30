import java.util.Arrays;

public class cyclicsort {
    public static void main(String[] args) {
        int [] array = {3,0,1};
System.out.println(sorting(array));
System.out.println(Arrays.toString(array));




    }
    static int sorting (int [] arr){
        int i = 0;
        int missing = 0;
        while (i < arr.length){
            int correct = arr[i];
            if(arr[i] < arr.length && arr[i] != arr[correct]){
                int temp = arr[i];
                arr[i] = arr[correct];
                arr[correct] = temp;
            }else {
                i++;
            }
            for(int index = 0; i<arr.length; index++) {
                if(index != arr[index]){
                   return  index;
                }
            }
            
           
        }
         
        return arr.length;
    }
}