package code.vipul.aoc2026;

import code.vipul.utils.AoCInputReader;

import java.util.*;

/**
 * https://adventofcode.com/2026/day/2
 */
public class Day2 {

    // roygbv
    private static final Map<Character, Integer> ORDER;
    private static final char[] OPTIMAL_ORDER = new char[]{'r', 'v', 'b', 'g', 'y', 'o'};

    static {
        ORDER = new HashMap<>();
        ORDER.put('r', 0);
        ORDER.put('o', 1);
        ORDER.put('y', 2);
        ORDER.put('g', 3);
        ORDER.put('b', 4);
        ORDER.put('v', 5);
    }

    public static void solve() {
        String line = AoCInputReader.read(Day2.class, false).get(0);
        int total = 0;
        Map<Character, Integer> freq = new HashMap<>();
        char current = 'r';
        for (char next : line.toCharArray()) {
            freq.merge(next, 1, Integer::sum);
            total += move(next, current);
            current = next;
        }

        int total2 = 0;
        current = 'r';
        for (char next : OPTIMAL_ORDER) {
            if (freq.containsKey(next)) {
                int loops = freq.get(next) - 1; // loops - 1 because xbbb means we have 2 loops of b
                total2 += move(next, current); // move from prev -> current
                total2 += loops * ORDER.size();
                current = next;
            }
        }

        System.out.println(total); // 3840
        System.out.println(total2); // 6493
    }

    private static int move(char nextChar, char curChar) {
        int next = ORDER.get(nextChar), cidx = ORDER.get(curChar);
        if (cidx == next) {
            return ORDER.size();
        } else if (next < cidx) {
            return (ORDER.size() - cidx) + next;
        } else { // next > cidx
            return (next - cidx);
        }
    }
}
