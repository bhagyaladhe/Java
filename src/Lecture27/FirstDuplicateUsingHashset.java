package Lecture27;

import java.util.HashSet;


public class FirstDuplicateUsingHashset {

        public static void main(String[] args) {
            int[] arr = {3, 5, 1, 4, 2, 5, 6};

            HashSet<Integer> obj = new HashSet<>();

            for (int i = 0; i < arr.length; i++) {
                if (!obj.add(arr[i])) {
                    System.out.println("First duplicate: " + arr[i]);
                    return;
                }
            }

            System.out.println("No any duplicate element");
        }
    }


