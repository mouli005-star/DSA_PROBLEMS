public class pattern1{
    public static void main(String[] args) {
        pattern1 p1 = new pattern1();
        p1.patters(5);
    }
   public void patters(int n) {
    int mid = (2*n)/2;
    for(int row = 1; row < 2*n; row++){
        if(row <= mid) {
            for(int col = 1; col <= row; col++){
            System.out.print(col);
            }}

        if(row > mid) {
            for(int j =2*n - row; j >= 1; j--){
            System.out.print('*');
            }
        }
         System.out.println( );
        
        }
       
    }

    }
