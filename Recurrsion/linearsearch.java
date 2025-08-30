import java.util.ArrayList;

public class linearsearch {
    public static void main(String[] args) {
        int [] num = {1,24,4,4,5,34,893,4,3,3,4,4,4,};
       System.out.println(linear(num, 354, 0));
       ArrayList <Integer> list = new ArrayList<>();
       System.out.println(linearall(num, 4, 0, list));
    }
    static int linear(int [] arr, int target, int i){
        if(arr[i] == target){
            return i;
        }
        if(i == arr.length -1){
            return 0;
        }
        return linear(arr, target, i+1);
        
    }
     
   static ArrayList linearall(int [] arr, int target, int i,ArrayList <Integer> list){
        if(arr[i] == target){
            list.add(i);
        }
        if(i == arr.length -1){
            return list;
        }
     return linearall(arr, target, i+1, list);
        
    }
}
