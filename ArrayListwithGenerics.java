package CollectionFramework;

import java.util.ArrayList;

public class ArrayListwithGenerics {
    static void main() {
        ArrayList<Object> list = new ArrayList<>();
        list.add(2.23);
        list.add("avd");
        list.add(32.04);
        list.add(79);
        list.add(true);
        System.out.println(list);
        for (int i = 0; i < list.size(); i++) {
            Object num = (Object) list.get(i);
            System.out.println(num);
        }
    }
}
