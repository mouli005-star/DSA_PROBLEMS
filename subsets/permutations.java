

public class permutations {
    public static void main(String[] args) {
        String ele = "abc";
        //ArrayList <String> ans = combspermues("", ele,0);
       System.out.println(combspermuese("", ele, 0)); }
    static int  combspermuese(String p, String up,int count){
        //up is the original string and the p where all permuates of up will there

    if(up.isEmpty()){
       
        return count;
    }
    char positionedch = up.charAt(0);
   
    for (int i = 0; i <= p.length(); i++) {
        String first = p.substring(0,i);
        String last = p.substring(i,p.length());
    combspermuese(first+positionedch+last,up.substring(1),count+1);
        
    }
    return count;
    }
}
