package day3

import scala.io.Source
import aoc.timed
import aoc.parseMatrix
import aoc.Position

// https://adventofcode.com/2026/day/3
object Day3:
  def distance(p: Position, q: Position): Double = 
    val dx = p.x - q.x
    val dy = p.y - q.y
    dx * dx + dy * dy

  def isSquare(p0: Position, p1: Position, p2: Position, p3: Position): Boolean = 
    val distances = List(p0, p1, p2, p3).combinations(2).map:
        case List(p, q) => distance(p, q)
      .toList.sorted
    distances match
      case List(a, b, c, d, e, f) if (a == b && a == c && a == d && e == f && e == 2 * a) => true
      case _ => false

  def part1(input: String): Int = 
    var trees = parseMatrix(input)(identity).filter((_, ch) => ch == '#').keySet
    trees.toList.combinations(2).foldLeft(List.empty[Set[Position]]):
        case (result, List(p0, p1)) => 
          val p2 = Position(p0.x, p1.y)
          val p3 = Position(p1.x, p0.y)
          val square = Set(p0, p1, p2, p3)
          if (square.size == 4 
                && !result.contains(square) 
                && trees.contains(p2) 
                && trees.contains(p3) 
                && isSquare(p0, p1, p2, p3))
            square :: result
          else
            result
      .size
  def part2(input: String): Int = ???

@main def main: Unit =
  val input = Source.fromFile("input/day3.txt").getLines().mkString("\n")
  timed():
    println(s"Part 1: ${Day3.part1(input)}")
  timed():
    println(s"Part 2: ${Day3.part2(input)}")

