package CollectionFramework;

import java.util.Arrays;

public class Anagram {
    static void main() {
        String str1="Silent";
        String str2="listen";
        char[] array1=str1.toLowerCase().toCharArray();
        char[] array2=str2.toLowerCase().toCharArray();
        Arrays.sort(array1);
        Arrays.sort(array2);
        System.out.println(Arrays.equals(array1,array2));

    }
}
