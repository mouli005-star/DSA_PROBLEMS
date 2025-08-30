public class gcdandlcm{
    public static void main(String[] args) {
        gcdandlcm g = new gcdandlcm();
        int a = 2;
        int b = 7;
        
        int lcm = Math.abs(a*b)/g.GCD(a,b);
        
        System.out.println(lcm);

    }
    public int GCD(int a, int b){
        if(a == 0){
            return b;
        }
        return GCD(b%a, a);
    }
}