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

  def parse(input: String): List[Location] =
    input.split("\n")
      .map(convert)
      .toList
  
  def part1(input: String): Position = 
    val locations = parse(input).map(p => p.id -> p).toMap
    solve(locations("SHOVEL"), locations)

  case class Equation(coefficients: Map[String, Int], result: Int):
    def toRow(ids: List[String]): Array[Double] = 
      ids.map(id => coefficients.getOrElse(id, 0).toDouble).toArray :+ result.toDouble

  def translateX(location: Location): Equation = translate(_.x)(location)
  def translateY(location: Location): Equation = translate(_.y)(location)

  def translate(get: Position => Int)(location: Location): Equation =
    location match
      case At(id, position) => Equation(Map(id -> 1), get(position))
      case From(id, position, from) => Equation(Map(id -> 1, from -> -1), get(position))
      case Between(id, from, to) => Equation(Map(id -> 2, from -> -1, to -> -1), 0)

  def addRow(target: Array[Double], source: Array[Double], factor: Double): Unit =
    target.indices.foreach(i => target(i) += source(i) * factor)

  def swapRows(matrix: Array[Array[Double]], a: Int, b: Int): Unit =
    val tmp = matrix(a)
    matrix(a) = matrix(b)
    matrix(b) = tmp

  def eliminate(matrix: Array[Array[Double]], variables: Int): List[(Int, Int)] =
    var pivotRow = 0
    var pivots = List.empty[(Int, Int)]

    for col <- 0 until variables do
      val candidate =
        (pivotRow until matrix.length)
          .find(row => math.abs(matrix(row)(col)) > 1e-10)

      candidate.foreach: row =>
        swapRows(matrix, pivotRow, row)

        for r <- pivotRow + 1 until matrix.length do
          val factor = -matrix(r)(col) / matrix(pivotRow)(col)
          addRow(matrix(r), matrix(pivotRow), factor)

        pivots = pivots :+ (pivotRow, col)
        pivotRow += 1

    pivots

  def connectedVariables(equations: List[Equation], start: String): Set[String] =
    @tailrec
    def loop(pending: Set[String], visited: Set[String]): Set[String] =
      if (pending.isEmpty)
        visited
      else
        val current = pending.head
        val related = equations
            .filter(_.coefficients.contains(current))
            .flatMap(_.coefficients.keys)
            .toSet

        loop((pending - current) ++ (related -- visited), visited + current)

    loop(Set(start), Set.empty)

  def calculate(equations: List[Equation]): Int = 
    val relevant = connectedVariables(equations, "X")
    val relevantEquations = 
      equations.filter(e => e.coefficients.keys.exists(relevant.contains))
    
    val variables = relevantEquations.flatMap(_.coefficients.keys).distinct.sorted
    val matrix = relevantEquations.map(_.toRow(variables)).toArray
    val pivots = eliminate(matrix, variables.size)
    val xColumn = variables.indexOf("X")
    val xRow = pivots.find(_._2 == xColumn).get._1
    val result = matrix(xRow)(variables.size) / matrix(xRow)(xColumn)
    result.toInt

  def part2(input: String): Position = 
    val locations = parse(input)
    val x = calculate(locations.map(translateX))
    val y = calculate(locations.map(translateY))
    Position(x, y)

@main def main: Unit =
  val input = Source.fromFile("input/day7.txt").getLines().mkString("\n")
  timed():
    println(s"Part 1: ${Day7.part1(input)}")
  timed():
    println(s"Part 2: ${Day7.part2(input)}")

