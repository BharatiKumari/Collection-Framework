package CollectionFramework;

import java.util.ArrayList;

public class Aldemo {
    static void main() {
        ArrayList<Integer> al=new ArrayList<>();
        al.add(1,34);//exception occurs because in array indexes cannot be skipped
        al.addFirst(23);
        al.addLast(64);
        System.out.println(al);
    }
}
