package Homework;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Integer> list = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {
            list.add((int) (Math.random() * 10) + 1);
        }
        System.out.println();
        System.out.println("Масив містить наступні значення: ");
        System.out.println(list);

        int sumOfSquaresOfElements = list.stream().map(element -> element * element).reduce(0, Integer::sum);
        System.out.println();
        System.out.println("Сума квадратів всіх елементів списку дорівнює: " + sumOfSquaresOfElements);

    }
}
