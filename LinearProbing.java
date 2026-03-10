package CollectionFramework;

public class LinearProbing {
    static int tablesize=10;
    static int table[]=new int[tablesize];
    static void insert(int key){
        int index=key%tablesize;
        while(table[index]!=0){
            index=(index+1)%tablesize;
        }
        table[index]=key;

    }
    static void display(){
        for (int i=0;i<tablesize;i++){
            System.out.println(i +"->"+table[i]);
        }
    }

    static void main() {
        insert(12);
        insert(13);
        insert(34);
        insert(10);
        insert(110);
        insert(55);
        insert(68);
        display();
    }
}
