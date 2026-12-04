package day3

import scala.io.Source
import aoc.timed
import aoc.parseMatrix
import aoc.Position

// https://adventofcode.com/2026/day/3
object Day3:
  def distance(p: Position, q: Position): Int = 
    val dx = p.x - q.x
    val dy = p.y - q.y
    dx * dx + dy * dy

  def isSquare(points: Set[Position]): Boolean = 
    val distances = points.toList.combinations(2).map:
        case List(p, q) => distance(p, q)
      .toList.sorted
    distances match
      case List(a, b, c, d, e, f) if (a == b && a == c && a == d && e == f && e == 2 * a) => true
      case _ => false

  def candidates(p: Position, q: Position): List[Set[Position]] =
    val dx = q.x - p.x
    val dy = q.y - p.y
    val r1 = Position(q.x - dy, q.y + dx)
    val s1 = Position(p.x - dy, p.y + dx)
    val r2 = Position(q.x + dy, q.y - dx)
    val s2 = Position(p.x + dy, p.y - dx)
    List(Set(p, q, r1, s1), Set(p, q, r2, s2))

  def parse(input: String): Set[Position] =
    parseMatrix(input)(identity).filter((_, ch) => ch == '#').keySet

  def part1(input: String): Int = 
    val trees = parse(input)
    trees.toList.combinations(2).map:
        case List(p0, p1) => Set()
          val p2 = Position(p0.x, p1.y)
          val p3 = Position(p1.x, p0.y)
          Set(p0, p1, p2, p3)
      .filter(_.size == 4)
      .filter(_.forall(trees.contains))
      .filter(isSquare)
      .distinct
      .size

  def part2(input: String): Int = 
    val trees = parse(input)
    trees.toList.combinations(2).flatMap:
        case List(p, q) => candidates(p, q)
      .filter(_.size == 4)
      .filter(_.forall(trees.contains))
      .filter(isSquare)
      .distinct
      .size

@main def main: Unit =
  val input = Source.fromFile("input/day3.txt").getLines().mkString("\n")
  timed():
    println(s"Part 1: ${Day3.part1(input)}")
  timed():
    println(s"Part 2: ${Day3.part2(input)}")

