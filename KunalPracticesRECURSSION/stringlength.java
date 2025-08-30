public class stringlength {
    public static void main(String[] args) {
        String ss = "abcd";
        //System.out.println(ss.length());
        System.out.println(length(ss, 0));
    }
    static int length(String s, int i){
        if(s.isEmpty()){
            return i;
        }
        return length(s.substring(1), i+1);

    }
}
