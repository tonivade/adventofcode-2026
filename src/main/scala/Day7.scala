package day7

import scala.io.Source
import aoc.timed
import aoc.Position
import day7.Day7.Location.At
import scala.annotation.tailrec

// https://adventofcode.com/2026/day/7
object Day7:

  enum Location:
    def id: String
    case At(id: String, position: Position)
    case From(id: String, position: Position, from: String)
    case Between(id: String, from: String, to: String)

  import Location.*

  val atPattern = """([A-Z]+) is at ([0-9]+),([0-9]+)""".r
  val fromPattern = """([A-Z]+) is ([\-\+]?[0-9]+),([\-\+]?[0-9]+) from ([A-Z]+)""".r
  val betweenPattern = """([A-Z]+) is between ([A-Z]+) and ([A-Z]+)""".r

  def convert(line: String): Location = 
    line match
      case atPattern(id, x, y) => At(id, Position(x.toInt, y.toInt))
      case fromPattern(id, x, y, from) => From(id, Position(x.toInt, y.toInt), from)
      case betweenPattern(id, from, to) => Between(id, from, to)

  def relative(from: Position, to: Position): Position = 
    Position(from.x + to.x, from.y + to.y)
  def between(from: Position, to: Position): Position = 
    Position((from.x + to.x) / 2, (from.y + to.y) / 2)

  def solve(start: Location, locations: Map[String, Location]): Position =
    start match
      case At(id, position) => position
      case From(id, position, from) => 
        relative(solve(locations(from), locations), position)
      case Between(id, from, to) => 
        between(solve(locations(from), locations), solve(locations(to), locations))

  def parse(input: String): Map[String, Location] =
    input.split("\n")
      .map(convert)
      .map(l => l.id -> l)
      .toMap
  
  def part1(input: String): Position = 
    val locations = parse(input)
    solve(locations("SHOVEL"), locations)

  def part2(input: String): Int = ???

@main def main: Unit =
  val input = Source.fromFile("input/day7.txt").getLines().mkString("\n")
  timed():
    println(s"Part 1: ${Day7.part1(input)}")
  timed():
    println(s"Part 2: ${Day7.part2(input)}")

