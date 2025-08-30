import java.util.ArrayList;

public class pattern2 {
    public static void main(String[] args) {
        patterss(5);
    }
    static void patterss (int n){
        for(int row = n; row >= 1 ; row--){
            for(int sp = 1; sp <= n-row; sp++){
                System.out.print(" ");
            }
            for(int col = row; col >=1; col--){
                System.out.print("*");
            }
            System.out.println( );
        }
    }
     static ArrayList sumoftir(int [] arr){
        ArrayList <Integer> list = new ArrayList<>();
        

    }
}
