
import java.util.Arrays;

public class mergesort {
    public static void main(String[] args) {
        int [] arr = {8,3,4,12,5,6};
        int [] ar = mergee(arr);
        System.out.println(Arrays.toString(ar));
        
    }
    static int [] mergee(int [] array){
        if(array.length == 1){
            return array;
        }
        int mid = array.length/2;
        int [] firsthalf = mergee(Arrays.copyOfRange(array, 0, mid));
        int [] secondhalf = mergee(Arrays.copyOfRange(array, mid, array.length));
    return merging(firsthalf, secondhalf);
    }
     
    static int [] merging(int [] first, int [] second){
        int [] narray = new int[first.length + second.length];
        int i = 0;
        int j = 0;
        int k = 0;
        while(i < first.length && j < second.length){
            if(first[i] < second[j]){
                narray[k] = first[i];
                i++;
            }else {
                narray[k] = second[j];
                j++;
            }
            k++;
        }
        while(i < first.length){
            narray[k] = first[i];
            i++;
            k++;
        }
        while(j < second.length){
            narray[k] = second[j];
            j++;
            k++;
        }
return narray;
    }
   
}
