package Lecture25;

import java.util.ArrayList;
import java.util.Collection;
public class CollectionMethods {
    public static void main(String[] args) {

        Collection<String> obj = new ArrayList<>();
        obj.add("Audi");
        obj.add("BMW");
        obj.add("Toyota");
        obj.add("Breeza");
        obj.remove("Breeza");
        System.out.println(obj.contains("BMW"));
        System.out.println(obj.size());


        System.out.println(obj);

        Collection<String> obj1 = new ArrayList<>();
        obj1.add("Car");
        obj1.addAll(obj);

        System.out.println(obj1);
        obj1.removeAll(obj);

    }
}
