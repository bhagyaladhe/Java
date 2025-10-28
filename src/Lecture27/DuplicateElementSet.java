package Lecture27;

import java.util.HashSet;
import java.util.Set;

public class DuplicateElementSet {


        public static void main(String[] args) {
            int[] arr = {7, 43, 15, 43, 71, 1,7, 9};

            Set<Integer> obj = new HashSet<>();

            for (int i = 0; i < arr.length; i++){
                if (!obj.add(arr[i])) {
                    System.out.println(arr[i]);
                }
            }
        }
    }




