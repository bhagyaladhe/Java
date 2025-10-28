package Lecture25;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class JavaCollectionPractice {
    public static void main(String[] args) {

        //Creating the List - Interger type
        List<Integer> obj = new ArrayList<>();
        obj.add(2);
        obj.add(5);
        obj.add(5);
        obj.add(3);
        obj.add(7);
        obj.add(12);
        obj.add(23);

        //Printing the List
        System.out.println("Printing the List: "+obj);

        //Printing the sorted arraylist
        Collections.sort(obj);
        System.out.println("Sorted List: "+obj);

        //Min and Max in List
        System.out.println("Max number in list: "+ Collections.max(obj));
        System.out.println("Min number in list: "+Collections.min(obj));

        //Reversed array list
        Collections.reverse(obj);
        System.out.println("Reversed arraylist: "+obj);
    }
}
