package org.example;

import java.util.Arrays;
import java.util.List;

public class Structured {

    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5);

        System.out.println("Using Traditional For Loop:" );
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }

        System.out.println("Using For Loop:" );
        for (Integer i : list) {
            System.out.println(i);
        }


    }
}
