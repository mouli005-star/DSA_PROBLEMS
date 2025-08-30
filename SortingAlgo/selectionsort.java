
import java.lang.reflect.Array;
import java.util.Arrays;

//package SortingAlgo;

public class selectionsort {
    public static void main(String[] args) {
        int [] array = {3,45,2,5,6,26,54};
        Selectionsorting(array);
        System.out.println(Arrays.toString(array));
        
    }
    static void Selectionsorting(int [] arra){
        for(int i = 0; i < arra.length; i++){
            int lastind = arra.length - 1-i;
            int maxind = Getmaxindex(arra,0,lastind);
            swap(arra,maxind,lastind);

        }
    }
    static int Getmaxindex(int [] arras, int start, int end){

        int max = start;
        for(int i = start; i <end; i++) {
            if(arras[max] < arras[i] ){
            max = i;
        }
        }
        return max;
    }
    static void swap(int [] arra, int first, int last){
        int temp = arra[first];
        arra[first] = arra[last];
        arra[last] = temp;
    }
    
}
