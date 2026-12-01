package day1

import scala.io.Source
import aoc.timed

// https://adventofcode.com/2026/day/1
object Day1:
  def part1(input: String): Int = 
    input.split("\n").groupMapReduce(identity)(_ => 1)(_ + _)
      .toList
      .sortBy(_._2)
      .reverse
      .take(3)
      .map(_._1)
      .map(_.toInt)
      .foldLeft(1)(_ * _)
  def part2(input: String): Int =
    input.split("\n").groupMapReduce(identity)(_ => 1)(_ + _)
      .toList
      .sortBy(_._2)
      .take(3)
      .map(_._1)
      .map(_.toInt)
      .foldLeft(1)(_ * _)

@main def main: Unit =
  val input = Source.fromFile("input/day1.txt").getLines().mkString("\n")
  timed():
    println(s"Part 1: ${Day1.part1(input)}")
  timed():
    println(s"Part 2: ${Day1.part2(input)}")

