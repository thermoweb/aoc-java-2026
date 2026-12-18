package org.thermoweb.aoc.days;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.thermoweb.aoc.Day;
import org.thermoweb.aoc.DaySolver;

@DaySolver(4)
public class Day4 implements Day {
    @Override
    public Optional<BigInteger> partOne(String input) {
        int result = Arrays.stream(input.split("\n"))
                .map(this::findMinimalPattern)
                .reduce(0, Integer::sum);
        return Optional.of(BigInteger.valueOf(result));
    }

    private int findMinimalPattern(String sequence) {
        for (int i = 1; i < sequence.length(); i++) {
            if (slicedBy(i, sequence)) {
                return i;
            }
        }
        return sequence.length();
    }

    private boolean slicedBy(int slice, String sequence) {
        List<String> strings = fixedSplit(slice, sequence);
        String s1 = strings.get(0);
        int maxLength = s1.length();
        for (int i = 0; i < maxLength; i++) {
            int finalI = i;
            if (strings.stream()
                    .map(s -> getChar(s, finalI))
                    .filter(c -> c != '?')
                    .distinct()
                    .count() > 1) {
                return false;
            }

        }
        return true;
    }

    private char getChar(String s, int pos) {
        if (pos >= s.length()) {
            return '?';
        } else {
            return s.toCharArray()[pos];
        }
    }

    private List<String> fixedSplit(int slice, String sequence) {
        int chunks = Math.ceilDiv(sequence.length(), slice);
        List<String> split = new ArrayList<>();
        for (int i = 0; i < chunks * slice; i += slice) {
            int end = Math.min(i + slice, sequence.length());
            String substring = sequence.substring(i, end);
            split.add(substring);
        }
//        System.out.println(sequence + " -> " + split);
        return split;
    }

    @Override
    public Optional<BigInteger> partTwo(String input) {
        return partOne(input.replace("\n", ""));
    }
}
