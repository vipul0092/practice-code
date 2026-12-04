package code.vipul.aoc2026;

import java.util.*;
import code.vipul.utils.AoCInputReader;

/**
 * https://adventofcode.com/2026/day/4
 */
public class Day4 {

    public static void solve() {
        List<String> lines = AoCInputReader.read(Day4.class, false);

        int ans = 0;
        StringBuilder big = new StringBuilder();
        for (String line : lines) {
            big.append(line);
            ans += getMin(line);
        }

        System.out.println(ans); // 8029
        System.out.println(getMin(big.toString())); // 1605
    }

    private static int getMin(String line) {
        Map<Character, List<Integer>> characterPositions = new HashMap<>();
        int ans = 0;
        for (int i = 0; i < line.length(); i++) {
            char ch = line.charAt(i);
            if (ch != '?') {
                characterPositions.putIfAbsent(ch, new ArrayList<>());
                characterPositions.get(ch).add(i);
            }
        }
        // all ? or one character means one character can repeat
        if (characterPositions.isEmpty() || characterPositions.size() == 1) {
            // System.out.println(1);
            return 1;
        }

        // Try each repeatable array size, min must be the number of unique characters, max can be the whole string
        // create a possible char array with the window size
        // and keep setting existing string characters in it based on their positions in the string and the window size
        // If we can fit them with no conflicts, i.e. no 2 characters going into the same position, that's the answer
        for (int size = characterPositions.size(); size <= line.length(); size++) {
            char[] possibles = new char[size];
            boolean possible = true;
            for (var entry : characterPositions.entrySet()) {
                char fixed = entry.getKey();
                for (int idx : entry.getValue()) {
                    int fixedIdx = idx % size;
                    if (!(possibles[fixedIdx] == fixed || possibles[fixedIdx] == '\u0000')) {
                        possible = false;
                        break;
                    }
                    possibles[fixedIdx] = fixed;
                }
                if (!possible) {
                    break;
                }
            }

            if (possible) {
                // System.out.println(size);
                ans = size;
                break;
            }
        }
        return ans;
    }
}
