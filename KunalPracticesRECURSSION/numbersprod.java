public class numbersprod {
    public static void main(String[] args) {
        System.out.println(product(100,5559));
    }
    static int product(int x, int y){
        if (x == 0 || y == 0){
            return 0;
        }
        if (x == 1){
            return y;
        }
     
        return y+product(x-1, y);
    }
}
