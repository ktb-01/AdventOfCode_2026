package day1;

import java.nio.file.*;
import java.util.*;
import java.io.IOException;

public class day1 {
    public static void main(String[] args) throws IOException {
        String content = Files.readString(Path.of("day1/day1input.txt"));
        String[] lines = content.split(System.lineSeparator());

        sortNumbers(lines);
    }

    public static void sortNumbers(String[] valueList) {
        HashMap<Integer, Integer> valueCounts = new HashMap<>();

        for (int i = 0; i < valueList.length; i ++) {
            Integer valueToCheck = Integer.parseInt(valueList[i]);

            if (valueCounts.containsKey(valueToCheck)) {
                valueCounts.replace(valueToCheck, valueCounts.get(valueToCheck) + 1);
            }
            else {
                valueCounts.put(valueToCheck, 1);
            }
        }

        // make an arrayList from the hashmap
        //entrySet gives all the key-value pairs in the hashmap
        // then sort the arrayList by value (amount of each value)

        ArrayList<Map.Entry<Integer, Integer>> sorted = new ArrayList<>(valueCounts.entrySet());
        sorted.sort(Map.Entry.comparingByValue());

        calculateTotal(sorted);

        calculateTotalPartTwo(sorted);
    }

    public static void calculateTotal(ArrayList<Map.Entry<Integer, Integer>> sortedList) {
        System.out.println(
                sortedList.get(sortedList.size()-1).getKey() *
                sortedList.get(sortedList.size()-2).getKey() *
                sortedList.get(sortedList.size()-3).getKey()
                );
    }

    public static void calculateTotalPartTwo(ArrayList<Map.Entry<Integer, Integer>> sortedList) {
        System.out.println(
                sortedList.get(0).getKey() *
                sortedList.get(1).getKey() *
                sortedList.get(2).getKey()
        );
    }
}