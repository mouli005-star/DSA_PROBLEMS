public class digitssum {
    public static void main(String[] args) {
        System.out.println(sumofdigits(1905, 0));
    }
    static int sumofdigits(int num, int sum){
        if(num == 0){
            return sum;
        }
        int digit = num %10;
        sum = sum +digit;
        return sumofdigits(num/10, sum);
    }
}
