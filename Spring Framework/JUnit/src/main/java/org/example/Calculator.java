package org.example;

import java.util.Arrays;
import java.util.List;

public class Calculator {

    List<Integer> numbers = Arrays.asList(2,4,6,8,10);

    public int sum(List numbers) {
        return numbers.stream().mapToInt(n -> (int) n).sum();
    }
}
