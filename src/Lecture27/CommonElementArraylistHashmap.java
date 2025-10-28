package Lecture27;
import java.util.ArrayList;
import java.util.HashMap;
public class CommonElementArraylistHashmap {
    public static void main(String[] args) {
            ArrayList<Integer> list = new ArrayList<>();
            list.add(11);
            list.add(22);
            list.add(33);
            list.add(44);

            HashMap<Integer, String> map = new HashMap<>();
            map.put(10, "A");
            map.put(20, "B");
            map.put(33, "C");
            map.put(44, "D");

            boolean found = false;

            for (int i = 0; i < list.size(); i++) {
                int item = list.get(i);
                if (map.containsKey(item)) {
                    System.out.println(item);
                    found = true;
                }
            }

            if (!found) {
                System.out.println("No any common element found.");
            }
        }
    }


