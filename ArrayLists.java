import java.util.*;
public class ArrayLists {

    public static void main (String[] args) {
        ArrayList<Integer> list = new ArrayList<>();

        // add element
        list.add(1);
        list.add(4);
        list.add(8);

        System.out.println(list);

        // get element

        System.out.println(list.get(0));

        // add element in between
        list.add(1,7);
        System.out.println(list);

        // set element
        list.set(1, 6);
        System.out.println(list);

        // remove ele
        list.remove(1);
        System.out.println(list);

        //size
        System.out.println(list.size());

        // loops
        for(int i =0; i<list.size();i++){
            System.out.print(list.get(i)+" ");
        } 
        System.out.println();

        //sorting
        Collections.sort(list);
        System.out.println(list);
    }
}