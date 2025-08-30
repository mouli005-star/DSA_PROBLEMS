public class stringsubs {
    public static void main(String[] args) {
        String c = "abc";
        subs(c, "");
    }
    static void subs(String ori, String sub){
        if(ori.isEmpty()){
            System.out.println(sub);
            return;
        }
        char ch = ori.charAt(0);
        subs(ori.substring(1), sub+ch);
        subs(ori.substring(1), sub);
        
    }
}
