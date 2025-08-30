public class countos {
    public static void main(String[] args) {

System.out.println(countings(302140001, 0));

    }
    static int countings(int n, int count){
        if(n == 0){
            return count;
        }
        if(n%10 == 0){
            count++;
        }
        
        
        return countings(n/10, count);
    }

}