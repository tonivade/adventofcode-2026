package day4

import scala.io.Source
import aoc.timed

// https://adventofcode.com/2026/day/4
object Day4:

  val colors = List('r', 'o', 'y', 'g', 'b', 'v')

  def minInstructions(barcode: String): Int = 
    (1 to barcode.length).find: k =>
      barcode.zipWithIndex
        .filter((ch, _) => ch != '?')
        .map(_._2)
        .groupBy(_ % k)
        .values
        .forall: positions =>
          positions.map(barcode).distinct.size == 1
    .get

  def part1(input: String): Int = 
    input.split("\n")
      .map(minInstructions)
      .sum

  def part2(input: String): Int = 
    minInstructions(input.split("\n").mkString)

@main def main: Unit =
  val input = Source.fromFile("input/day4.txt").getLines().mkString("\n")
  timed():
    println(s"Part 1: ${Day4.part1(input)}")
  timed():
    println(s"Part 2: ${Day4.part2(input)}")

