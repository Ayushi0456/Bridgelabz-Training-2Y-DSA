import java.util.*;

class MyHashMap {
    private int SIZE = 10;
    private LinkedList<Node>[] table;

    class Node {
        int key, value;
        Node(int k, int v){
            key = k;
            value = v;
        }
    }

    MyHashMap(){
        table = new LinkedList[SIZE];
        for(int i=0;i<SIZE;i++){
            table[i] = new LinkedList<>();
        }
    }

    int hash(int key){
        return key % SIZE;
    }

    void put(int key, int value){
        int index = hash(key);
        for(Node node : table[index]){
            if(node.key == key){
                node.value = value;
                return;
            }
        }
        table[index].add(new Node(key,value));
    }

    int get(int key){
        int index = hash(key);
        for(Node node : table[index]){
            if(node.key == key) return node.value;
        }
        return -1;
    }

    public static void main(String[] args){
        MyHashMap map = new MyHashMap();
        map.put(1,10);
        map.put(2,20);

        System.out.println(map.get(1));
    }
}
