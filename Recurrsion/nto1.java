public class nto1{
    public static void main(String[] args) {

    nto1 n = new nto1();
    n.func(5);
    

    }
    public void  func(int n){
        
        if(n == 0 ){
            return;
        }
        func(n-1);
        System.out.println(n);
        
    }
}