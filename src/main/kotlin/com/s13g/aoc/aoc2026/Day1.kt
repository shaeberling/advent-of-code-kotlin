package com.s13g.aoc.aoc2026

import com.s13g.aoc.Result
import com.s13g.aoc.Solver
import com.s13g.aoc.mul
import com.s13g.aoc.resultFrom

/**
 * --- Day 1: Dusty Shed ---
 * https://adventofcode.com/2026/day/1
 */
class Day1 : Solver {
    override fun solve(lines: List<String>): Result {
        val counts = lines.groupingBy { it }.eachCount()
        val mostOften = counts.keys.sortedByDescending { counts[it] }.map { it.toLong() }.subList(0, 3).mul()
        val leastOften = counts.keys.sortedBy { counts[it] }.map { it.toLong() }.subList(0, 3).mul()
        return resultFrom(mostOften, leastOften)
    }
}
