package org.thermoweb.aoc.days;

import java.math.BigInteger;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.thermoweb.aoc.Day;
import org.thermoweb.aoc.DayRunner;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day2Test {
    private final Day day = new Day2();

    @Test
    void test_part_one() throws Exception {
        assertEquals(Optional.of(BigInteger.valueOf(30)), day.partOne("vbgyor"));
    }

    @Test
    void test_part_one_2() throws Exception {
        assertEquals(Optional.of(BigInteger.valueOf(35)), day.partOne("vvvvvv"));
    }

    @Test
    void test_part_two() throws Exception {
        assertEquals(Optional.of(BigInteger.valueOf(33)), day.partTwo("vrvbvg"));
    }
}
