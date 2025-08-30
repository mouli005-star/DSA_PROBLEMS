public class firstUppercase {
    public static void main(String[] args) {
        System.out.println(Character.isUpperCase('C'));
       String name = "geeksforgeeKJKIOHUKZs";
       System.out.println(Uppercase(name, name.length() - 1)); 
    }
    static char Uppercase(String str, int i ){
        if (i < 0){
            return 'N';
        }
        if(Character.isUpperCase(str.charAt(i))) {
            return str.charAt(i);
        } 
           
            
            return  Uppercase(str, i-1);
        
       
     

    }

}
