package day1

import scala.io.Source
import aoc.timed

// https://adventofcode.com/2026/day/1
object Day1:

  def parse(input:String): List[Int] =
    input.split("\n")
      .map(_.toInt)
      .groupMapReduce(identity)(_ => 1)(_ + _)
      .toList
      .sortBy(_._2)
      .map(_._1)

  def part1(input: String): Int = 
    parse(input)
      .reverse
      .take(3)
      .product

  def part2(input: String): Int =
    parse(input)
      .take(3)
      .product

@main def main: Unit =
  val input = Source.fromFile("input/day1.txt").getLines().mkString("\n")
  timed():
    println(s"Part 1: ${Day1.part1(input)}")
  timed():
    println(s"Part 2: ${Day1.part2(input)}")

