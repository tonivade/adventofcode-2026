package day2

import scala.io.Source
import aoc.timed
import scala.annotation.tailrec

// https://adventofcode.com/2026/day/2
object Day2:
  @tailrec
  def search1(waypoints: String, program: String, start: Int, skip: Int): Int =
    val result = waypoints.drop(skip).foldLeft((program, start)):
      case (("", steps), ch) =>
        ("", steps)
      case ((current, steps), ch) if current.head == ch => 
        (current.tail, steps + 1)
      case ((current, steps), ch) => 
        (current, steps + 1)
    if (result._1 == "")
      result._2
    else
      search1(waypoints, result._1, result._2, 0)

  @tailrec
  def search2(waypoints: String, program: Map[Char, Int], steps: Int, skip: Int): Int =
    if (program.isEmpty)
      steps
    else
      val (letter, maxSteps) = program.keys.map(k => (k, search1(waypoints, k + "", 0, skip))).maxBy(_._2)
      val next = program(letter) - 1
      if (next == 0)
        search2(waypoints, program.removed(letter), steps + maxSteps, (skip + maxSteps) % waypoints.size)
      else
        search2(waypoints, program.updated(letter, next), steps + maxSteps, (skip + maxSteps) % waypoints.size)

  def part1(waypoints: String, program: String): Int = 
    search1(waypoints, program, 0, 1)

  def part2(waypoints: String, program: String): Int = 
    val freq = program.groupMapReduce(identity)(_ => 1)(_ + _)
    search2(waypoints, freq, 0, 1)

@main def main: Unit =
  val program = Source.fromFile("input/day2.txt").getLines().mkString("\n")
  val waypoints = "roygbv"
  timed():
    println(s"Part 1: ${Day2.part1(waypoints, program)}")
  timed():
    println(s"Part 2: ${Day2.part2(waypoints, program)}")

