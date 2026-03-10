package CollectionFramework;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class Mergell {
    static void main() {
        List<Integer> l1=new LinkedList<>(Arrays.asList(1,2,3,4,5));
        List<Integer> l2=new LinkedList<>(Arrays.asList(6,7,8,9,10));
        System.out.println("LL 1"+l1);
        System.out.println("LL 2"+l2);
        //merge both LL
        l1.addAll(l2);
        System.out.println("L1 followed by L2 "+l1);
        l2.addAll(l1);
        System.out.println("L2 followed by L1"+ l2);//prints l2 followed by updated or appended l1
    }
}
