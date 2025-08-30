public class reversenum {
   // static double   reverse2(int n, int power){
     //   if (n == 0){
     //       return 0;
     //   }
     //   int rem = n%10;
    //    double p = Math.pow(10, power-1);
   //     return rem*p + reverse2(n/10,power-1);
   // }///
    public static void main(String[] args) {
      
       // System.out.println(reverse2(2456,4));
        palodrame(62626);
    }
    static boolean palodrame(int n){
        if(n == reverse(n)){
            System.out.println(n);
            System.out.println("It is palandrome"
            );
            return true;
        }else {
             System.out.println("not a palanddrome");
            return false;
           
        }
    }
    static int sum = 0;
    static int reverse(int n){
        
        if(n == 0){
            return 0;
            
        }
        int rem =  n%10;
        sum = sum*10 +rem;
        reverse(n/10);
        return sum;
    }
}
