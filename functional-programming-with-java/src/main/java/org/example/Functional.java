package org.example;

import java.util.Arrays;
import java.util.List;

public class Functional {

    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 8 , 9, 10);

        System.out.println("Using Lambda Expression:" );
        list.forEach(i -> System.out.println(i));

        System.out.println("Using Method Reference:" );
        list.forEach(System.out::println);

        System.out.println("Using Stream API:" );
        list.stream().forEach(System.out::println);

        oddEven(list);

        even(list);

        System.out.println("Square of the numbers:" );
        square(list);

        System.out.println("Cube of the odd numbers:" );
        cubeOfOdd(list);
    }

    private static void oddEven(List list) {
        list.stream().forEach(i -> {
            if ((int)i % 2 == 0) {
                System.out.println("Even: " + i);
            } else {
                System.out.println("Odd: " + i);
            }
        });
    }

    private static void even (List list) {
        list.stream().filter(i -> (int)i % 2 == 0).forEach(System.out::println);
    }

    private static void square (List list) {
        list.stream().map(i -> (int)i * (int)i).forEach(System.out::println);
    }

    private static void cubeOfOdd (List list) {

        list.stream().filter(i -> (int)i % 2 != 0).map(i -> (int)i * (int)i * (int)i).forEach(System.out::println);
        //list.stream().map(i -> (int)i * (int)i * (int)i).forEach(System.out::println);
    }
}
