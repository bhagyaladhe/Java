package Lecture27;

import java.util.HashMap;

public class DuplicateUsingHashMap {

        public static void main(String[] args) {
            int[] arr = {11, 20, 32, 32, 67, 45, 11};

            HashMap<Integer, Integer> obj = new HashMap<>();

            for (int i = 0; i < arr.length; i++) {
                obj.put(arr[i], obj.getOrDefault(arr[i], 0) + 1);
            }

            for (int key : obj.keySet()) {
                if (obj.get(key) > 1) {
                    System.out.println(key);
                }
            }
        }
    }


