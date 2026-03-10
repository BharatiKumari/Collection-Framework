package CollectionFramework;

import java.util.HashSet;
import java.util.Set;

public class Isogram {
    static void main() {
        String str="Hash t@112";
        int count=str.length();
        Set<Character> hs=new HashSet<>();
        for (char c:str.toCharArray()){
            hs.add(c);
        }
        if(count== hs.size()){
            System.out.println("Isogram");
        }
        else{
            System.out.println("Not an isogram");
        }
    }
}
