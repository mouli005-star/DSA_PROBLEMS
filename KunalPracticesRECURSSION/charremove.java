public class charremove {
    public static void main(String[] args) {
        String s = "baccad";
        System.out.println(recursion(s, 0, ""));
        
    }
    static char recursion(String str, int i, char ans){
        if(i == str.length() -1){
            return ans;
        }
        if(str.charAt(i) != 'a'){
            ans = str.charAt(i);
        }

        
          return   ans + recursion(str, i+1, ans);
        

    }
}
