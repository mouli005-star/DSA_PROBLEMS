public class factorial {
    public static void main(String[] args) {
        int factorrial = facto(5);
        System.out.println(factorrial);
    }
    static int facto(int n ){
       
        if(n == 0){
            return 1;
        }
        return n*facto(n-1);
    }
}
