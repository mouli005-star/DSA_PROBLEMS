public class pattern3 {
    public static void main(String[] args) {
        pattern3 p3 = new pattern3();
        p3.prob3(5);
    }
    public void prob3(int n){
        for(int row = n-1; row >=0; row--){

            for(int i = row; i < n-1 ; i++){
                System.out.print(" ");
            }
            for(int coll = 2*row +1 ; coll >=1 ; coll--){
                System.out.print("*");
            }
           
            
            System.out.println(" ");

        }
    }
}
