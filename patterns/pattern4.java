public class pattern4 {
   
    public static void main(String[] args) {
        pattern4 p4 = new pattern4();
        p4.prob3(5);
    }
    public void prob3(int n){
        for(int row = n-1; row >=0; row--){

            for(int i = row; i < n-1 ; i++){
                System.out.print(" ");
            }
            for(int coll = row ; coll >=1 ; coll--){
                System.out.print("*");
            }
            
            
            System.out.println(" ");

        }
    }
}


