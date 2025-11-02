import java.util.HashSet;

public class Recursion2{
    
    
    public static String[] keypad = {".","abc","def","ghi","jkl","mno","pqrs","tu","vwx","yz"};
    public static void comb (int n, String sb,String newString){
        if(n == sb.length()){
            System.out.println(newString);
            return;
        }
        String map = keypad[sb.charAt(n)-'0'];
        for(int i = 0; i<map.length();i++){
            comb(n+1, sb, newString+map.charAt(i));
        }

    
    }  
    
    public static void main(String args[]) {
       String sb= "23";
       comb(0, sb, "");
    }
}
