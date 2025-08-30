
import java.util.ArrayList;

public class insidebody {
    public static void main(String[] args) {
        int [] arr = {1,2,4,3,4,4,4,0};
        System.out.println(dups(arr, 4, 0));
        
    }
    static ArrayList dups(int [] array, int target, int i){
        
        ArrayList <Integer> list = new ArrayList<>();
         if(i == array.length){
            return list;
        }
        if(array[i] == target){
            list.add(i);
        }
       
        ArrayList <Integer> belowanswers = dups(array, target, i+1);
        list.addAll(belowanswers);
        return  list;
    }
}
