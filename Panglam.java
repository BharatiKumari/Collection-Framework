package CollectionFramework;
import  java.util.*;
public class Panglam {
    static void main() {
        String str="Pack my box with five dozen of liquor jars";
        String Str=str.toLowerCase();
        Set<Character> letter=new HashSet<>();
        for(char c:str.toCharArray()){
            if(Character.isLetter(c)){
                letter.add(c);
            }
        }
        if (letter.size()==26){
            System.out.println("Panglam");
        }
        else {
            System.out.println("Not a Panglam");
        }
    }
}
