package code.vipul.aoc2026;

import java.util.*;
import code.vipul.utils.AoCInputReader;

/**
 * https://adventofcode.com/2026/day/1
 */
public class Day1 {

    record NumFreq(long num, int freq){}

    public static void solve() {
        List<Long> numbers = AoCInputReader.read(Day1.class, false)
                .stream().map(Long::parseLong).toList();

        Map<Long, Integer> frequencies = new HashMap<>();
        for (long number : numbers) {
            frequencies.merge(number, 1, Integer::sum);
        }
        List<NumFreq> numFreqs = new ArrayList<>();
        for (var entry : frequencies.entrySet()) {
            numFreqs.add(new NumFreq(entry.getKey(), entry.getValue()));
        }

        numFreqs.sort((numFreq1, numFreq2) -> {
            if (numFreq1.freq == numFreq2.freq) return 0;
            return Integer.compare(numFreq1.freq, numFreq2.freq);
        });

        int len = numFreqs.size();
        long ans1 = numFreqs.get(len-1).num * numFreqs.get(len-2).num * numFreqs.get(len-3).num;
        long ans2 = numFreqs.get(0).num * numFreqs.get(1).num * numFreqs.get(2).num;

        System.out.println(ans1); // 689672100
        System.out.println(ans2); // 157068288
    }
}
