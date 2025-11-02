import java.util.*;


public class Strings{
    public static void main(String args[]) {
        StringBuilder sb = new StringBuilder( "ABCD");
        System.out.println(sb);

        //charAt
        System.out.println(sb.charAt(0));

        //set char at index 0
        sb.setCharAt(0, 'p');
        System.out.println(sb);

        // insert at index 0
        sb.insert(0, 's');
        System.out.println(sb);

        //delete s at  index 0
        sb.delete(0, 1);
        System.out.println(sb);

        //append => add at end
        sb.append("o");
        sb.append("p");
        System.out.println(sb);

        System.out.println(sb.length());

        //Reverse the string
        for(int i=0;i<sb.length()/2; i++){
            int front= i;
            int back = sb.length()-1-i;

            char frontchar = sb.charAt(front);
            char backchar = sb.charAt(back);

            sb.setCharAt(front, backchar);
            sb.setCharAt(back, frontchar);
        }
        System.out.println(sb);

        
    }
}