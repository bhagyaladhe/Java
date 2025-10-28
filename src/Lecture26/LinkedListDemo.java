package Lecture26;
import java.util.Iterator;
import java.util.LinkedList;
public class LinkedListDemo {
    public static void main(String[] args) {
        LinkedList<Object> list = new LinkedList<>();
        list.add("Apple");
        list.add("Banana");
        list.add(67);
        list.add(67.4f);

        list.addFirst("Custurd apple");
        list.addLast("Mango");
        System.out.println(list);

        list.add(1,"Mango");
        System.out.println(list);

        list.remove(3);
        System.out.println(list);

        System.out.println(list.get(2));

        list.set(3,"Watermelon");
        System.out.println(list);

        for(int i=0;i< list.size(); i++){
            System.out.println(list.get(i));
        }

        for(Object element: list){
            System.out.println(element);
        }

        Iterator obj = list.iterator();
        while(obj.hasNext()){
            System.out.println(obj.next());
        }
    }
}
