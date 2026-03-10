package CollectionFramework;
import java.util.*;
public class SetTypes {
    static void main() {
        Set<Integer> hs=new HashSet<>(Arrays.asList(20,30,50,80,10));
        Set<Integer> lhs=new LinkedHashSet<>(Arrays.asList(20,50,10,40,30));
        Set<Integer> ts=new TreeSet<>(Arrays.asList(10,30,60,50,40));
        System.out.println(hs);//unordered set
        System.out.println(lhs);//ordered
        System.out.println(ts);//sorted

    }
}
