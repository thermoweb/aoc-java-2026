package org.thermoweb.aoc.days;

import java.math.BigInteger;
import java.util.Optional;

import org.thermoweb.aoc.Day;
import org.thermoweb.aoc.DaySolver;

@DaySolver(2)
public class Day2 implements Day {

    private static final String BASE_PATTERN = "roygbvroygbv";

    @Override
    public Optional<BigInteger> partOne(String input) {
        return compute(input);
    }

    private static Optional<BigInteger> compute(String input) {
        char start = 'r';
        int distance = 0;
        for (char c : input.toCharArray()) {
            distance += distance(start, c);
            start = c;
        }

        return Optional.of(BigInteger.valueOf(distance));
    }

    private static Integer distance(char start, char end) {
        int startIndex = BASE_PATTERN.indexOf(start);
        String sub = BASE_PATTERN.substring(startIndex + 1);
        return sub.indexOf(end) + 1;
    }

    @Override
    public Optional<BigInteger> partTwo(String input) {
        String r = input.replaceAll("[^r]", "");
        String v = input.replaceAll("[^v]", "");
        String b = input.replaceAll("[^b]", "");
        String g = input.replaceAll("[^g]", "");
        String y = input.replaceAll("[^y]", "");
        String o = input.replaceAll("[^o]", "");

       String program = r + v + b + g + y + o;
       return partOne(program);
    }
}
