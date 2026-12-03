package day3;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class day3 {
    public static void main(String[] args) throws IOException {
        String content = Files.readString(Path.of("day3/day3input.txt"));
        String[] lines = content.split(System.lineSeparator());

        int part1 = findTheHash(lines);
        int part2 = findDiagonalSquares(lines) + findTheHash(lines);

        System.out.println("Part 1 answer: " + part1);
        System.out.println("Part 2 answer: " + part2);
    }

    public static Integer findTheHash(String[] lines) {
        Integer squares = 0;

        for (int i = 0; i < lines.length; i++) {
            String hash = "#";
            ArrayList<Integer> hashLocations = new ArrayList<Integer>();
            int lastIndex = 0;

            while (lastIndex != -1) {

                lastIndex = lines[i].indexOf(hash, lastIndex);

                if (lastIndex != -1) {
                    hashLocations.add(lastIndex);
                    lastIndex += 1;
                }
            }


            for (int a = 0; a < hashLocations.size() - 1; a++) {

                for (int b = a + 1; b < hashLocations.size(); b++) {
                    Integer leftHash = hashLocations.get(a);
                    Integer rightHash = hashLocations.get(b);

                    Integer sum = rightHash - leftHash;

                    Integer bottomLine = i + sum;

                    if (bottomLine < lines.length) {

                        char charAtBottomLeft = lines[bottomLine].charAt(leftHash);
                        char charAtBottomRight = lines[bottomLine].charAt(rightHash);

                        if (charAtBottomLeft == '#' && charAtBottomRight == '#') {
                            squares++;

                        }
                    }
                }
            }
        }
        return squares;
    }

    public static int findDiagonalSquares(String[] lines) {

        int squares = 0;

        for (int i = 0; i < lines.length; i++) {

            for (int j = 0; j < lines[i].length(); j++) {

                if (lines[i].charAt(j) == '#') {

                    for (int row = i + 1; row < lines.length; row++) {
                        for (int col = j + 1; col < lines[row].length(); col++) {
                            if (lines[row].charAt(col) == '#') {

                                int down = row - i;
                                int across = col - j;

                                int bottomRow = row + across;
                                int bottomCol = col - down;
                                int leftRow = bottomRow - down;
                                int leftCol = bottomCol - across;

                                if (bottomRow < lines.length && bottomCol >= 0 &&
                                        bottomCol < lines[bottomRow].length() &&
                                        leftRow >= 0 && leftRow < lines.length && leftCol >= 0 &&
                                        leftCol < lines[leftRow].length()) {

                                    if (lines[bottomRow].charAt(bottomCol) == '#' &&
                                            lines[leftRow].charAt(leftCol) == '#') {

                                        squares++;
                                    }
                                }
                            }

                        }
                    }
                }
            }
        }
        return squares;
    }
}
