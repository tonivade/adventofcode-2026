package day2

import scala.io.Source
import aoc.timed
import scala.annotation.tailrec

// https://adventofcode.com/2026/day/2
object Day2:
  @tailrec
  def search(waypoints: String, program: String, start: Int): (String, Int) =
    val result = waypoints.foldLeft((program, start)):
      case (("", steps), ch) =>
        ("", steps)
      case ((current, steps), ch) if current.head == ch && current.tail == "" => 
        ("", steps)
      case ((current, steps), ch) if current.head == ch => 
        (current.tail, steps + 1)
      case ((current, steps), ch) => 
        (current, steps + 1)
    if (result._1 == "")
      result
    else
      search(waypoints, result._1, result._2)

  def part1(waypoints: String, program: String): Int = 
    search(waypoints, waypoints.head + program, 0)._2

  def part2(waypoints: String, program: String): Int = ???

@main def main: Unit =
  val program = Source.fromFile("input/day2.txt").getLines().mkString("\n")
  val waypoints = "roygbv"
  timed():
    println(s"Part 1: ${Day2.part1(waypoints, program)}")
  timed():
    println(s"Part 2: ${Day2.part2(waypoints, program)}")

