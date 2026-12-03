package day2;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class day2 {
    public static void main(String[] args) throws IOException {
        String content = Files.readString(Path.of("day2/day2input.txt"));

        System.out.println("part 1 answer:");
        findNextOccurenceOfLetter(content);

        // use the same method, but sort the letters first
        System.out.println("part 2 answer:");
        String newcontent = sortLettersTwo(content);
        findNextOccurenceOfLetter(newcontent);

    }

    public static void findNextOccurenceOfLetter(String inputString) {
        String instructions = "roygbvroygbv";
        int totalMoves = 0;

        for (int i = 0; i < inputString.length(); i++) {
            if (i == 0) {
                String initialLetter = "r";
                String newInstructions = "roygbvroygbv";

                String newIntsructions = newInstructions.substring(instructions.indexOf(initialLetter) + 1);
                int move = newIntsructions.indexOf(inputString.charAt(i)) + 1;

                totalMoves += move;

            } else {
                String initialLetter = String.valueOf(inputString.charAt(i-1));
                String newInstructions = "roygbvroygbv";


                String newIntsructions = newInstructions.substring(instructions.indexOf(initialLetter) + 1);
                int move = newIntsructions.indexOf(inputString.charAt(i)) + 1;

                totalMoves += move;
            }

        }
        System.out.println(totalMoves);
    }

        public static String sortLettersTwo(String inputString) {
            String content = inputString;
            String newcontent = "";
            String order = "rvbgyor";

            for (int i = 0; i < order.length(); i++) {
                String letter = String.valueOf(order.charAt(i));

                while (content.contains(letter)) {
                    newcontent = newcontent + letter;
                    content = content.replaceFirst(letter, "");
                }
            }
            return newcontent;
        }

    }
