package code.vipul.aoc2026;

import java.util.*;
import code.vipul.utils.AoCInputReader;

/**
 * https://adventofcode.com/2026/day/3
 */
public class Day3 {

    record Pos(float i, float j){
        float dist(Pos p) {
            return Math.abs(i-p.i) + Math.abs(j-p.j);
        }
    }

    public static void solve() {
        List<String> lines = AoCInputReader.read(Day3.class, false);
        List<Pos> positions = new ArrayList<>();

        for (int i = 0; i < lines.size(); i++) {
            for (int j = 0; j < lines.get(0).length(); j++) {
                if (lines.get(i).charAt(j) == '#') {
                    positions.add(new Pos(i, j));
                }
            }
        }
        Set<Pos> posSet = new HashSet<>(positions);

        int total = 0, total2 = 0;
        for (int i = 0; i < positions.size(); i++) {
            for (int j = i + 1; j < positions.size(); j++) {
                // Assume p1 and p2 are the 2 diagonally opposite vertices
                Pos p1 = positions.get(i), p2 = positions.get(j);

                // Find the mid-point
                float midi = (p1.i + p2.i)/2, midj = (p1.j + p2.j)/2;
                // Find the diff between i & j of the mid-point and the 2 fixed points
                float diffi = Math.abs(midi - p1.i), diffj = Math.abs(midj - p2.j);

                // For the other 2 points to select, i & j have 2 candidates
                // From the mid-point, shift `diff j` in the i direction and shift `diff i` in the j direction
                float p3i = midi - diffj, p3j = midj + diffi;
                float p4i = midi + diffj, p4j = midj - diffi;

                // Since there are 2 i's and 2 j's, you get 2 pairs to check
                Pos p3_1 = new Pos(p3i, p3j), p4_1 = new Pos(p4i, p4j);
                Pos p3_2 = new Pos(p3i, p4j), p4_2= new Pos(p4i, p3j);
                if (isValid(posSet, p1, p2, p3_1, p4_1) || isValid(posSet, p1, p2, p3_2, p4_2)) {
                    if (Math.abs(p1.i - p2.i) == Math.abs(p1.j - p2.j)) { // for part 1, there should be no rotation
                        total++;
                    }
                    total2++;
                }
            }
        }

        // Divide by 2 because a square will be counted twice as there are 2 diagonally opposite vertices pair in a sq
        System.out.println(total/2); //427
        System.out.println(total2/2); // 2675
    }

    private static boolean isValid(Set<Pos> posSet, Pos p1fixed, Pos p2fixed, Pos p3, Pos p4) {
        return posSet.contains(p3) && posSet.contains(p4)
                && !p1fixed.equals(p3) && !p1fixed.equals(p4)
                && !p2fixed.equals(p3) && !p2fixed.equals(p4)
                && p1fixed.dist(p3) == p2fixed.dist(p3)
                && p1fixed.dist(p4) == p2fixed.dist(p4);
    }
}
