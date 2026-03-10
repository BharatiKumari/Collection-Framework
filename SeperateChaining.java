package CollectionFramework;

import java.util.LinkedList;

public class SeperateChaining {
    static int tablesize=10;
    static LinkedList<Integer> []table=new LinkedList[tablesize];
    static void insert(int key){
        int index=key%tablesize;
        if(table[index]==null){
            table[index]=new LinkedList<>();
        }
        table[index].add(key);
    }
    static void display(){
        for (int i=0;i<tablesize;i++){
        System.out.println(i+" ->");
        if (table[i]!=null){
            for (int value:table[i]){
                System.out.println(value+ " ");
            }
        }
            System.out.println();
        }
    }

    static void main() {
        insert(22);
        insert(34);
        insert(45);
        insert(52);
        insert(15);
        insert(14);
        insert(10);
        display();
    }
}
