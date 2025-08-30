public class Maths {
    public static void main(String[] args) {
        for(int i = 0; i<=40; i++){

        
       System.out.println((Check(i)));

        }}
        static boolean Check(int n){
             for (int i = 2; i <= (int)Math.sqrt(n); i++){
            if(n%i == 0){
                System.out.printf("%d is Not a prime num ",n);
                return true;
            }
            }
            System.out.printf("%d is Prime number ",n);
            return false;
        }
    }

