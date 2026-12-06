package day6

import scala.io.Source
import aoc.timed
import scala.annotation.tailrec
import scala.collection.immutable.Queue
import aoc.Position

// https://adventofcode.com/2026/day/6
object Day6:
  def distances(graph: Map[Int, Array[Int]])(start: Int): Map[Int, Int] =
    @tailrec
    def loop(queue: Queue[Int], visited: Map[Int, Int]): Map[Int, Int] =
      if (queue.isEmpty)
        visited
      else
        val (current, rest) = queue.dequeue
        val next = graph(current).filterNot(visited.contains)
        val updated = next.map(_ -> (visited(current) + 1))
        loop(rest.enqueueAll(next), visited ++ updated)

    loop(Queue(start), Map(start -> 0))

  def parse(input: String): Map[Int, Array[Int]] =
    input.split("\n")
      .map(_.split("-"))
      .flatMap:
        case Array(a, xs) => xs.split(",").flatMap(b => List(a.toInt -> b.toInt, b.toInt -> a.toInt))
      .groupMap(_._1)(_._2)

  def part1(input: String): Int = 
    val graph = parse(input)

    val corners = graph.collect:
      case (id, neighbors) if neighbors.size == 2 => id

    val distancesFromCorners = corners.map(distances(graph))

    graph.keys.minBy: id =>
      distancesFromCorners.map(_(id)).max

  def coordinates(graph: Map[Int, Array[Int]]): Map[Int, Position] =
    val corners = graph.collect:
        case (id, neighbors) if neighbors.size == 2 => id
      .toList

    val cA = corners.head
    val dA = distances(graph)(cA)

    val List(cB, cC) = corners.tail.sortBy(dA).take(2)

    val width = dA(cB)
    val height = dA(cC)

    val dB = distances(graph)(cB)
    val dC = distances(graph)(cC)

    graph.keys
      .map(l => l -> Position((dA(l) - dB(l) + width) / 2, (dA(l) - dC(l) + height) / 2))
      .toMap

  def orient(
    p1: Position, p2: Position, p3: Position,
    r1: Position, r2: Position, r3: Position): Position => Position =

    val dx2 = p2.x - p1.x
    val dy2 = p2.y - p1.y
    val dx3 = p3.x - p1.x
    val dy3 = p3.y - p1.y

    val rx2 = r2.x - r1.x
    val ry2 = r2.y - r1.y
    val rx3 = r3.x - r1.x
    val ry3 = r3.y - r1.y

    val transformations = List[Position => Position](
      p => Position(p.x, p.y),
      p => Position(-p.x, p.y),
      p => Position(p.x, -p.y),
      p => Position(-p.x, -p.y),
      p => Position(p.y, p.x),
      p => Position(-p.y, p.x),
      p => Position(p.y, -p.x),
      p => Position(-p.y, -p.x)
    )

    val transform = transformations.find: f =>
      val a = f(Position(dx2, dy2))
      val b = f(Position(dx3, dy3))
      a == Position(rx2, ry2) && b == Position(rx3, ry3)
    .get

    p =>
      val rotated = transform(Position(p.x - p1.x, p.y - p1.y))
      Position(rotated.x + r1.x, rotated.y + r1.y)

  def part2(input: String, p1: Position, p2: Position, p3: Position, target: Int): Position = 
    val graph = parse(input)

    val grid = coordinates(graph)

    val transform = orient(grid(1), grid(2), grid(3), p1, p2, p3)

    transform(grid(target))

@main def main: Unit =
  val input = Source.fromFile("input/day6.txt").getLines().mkString("\n")
  timed():
    println(s"Part 1: ${Day6.part1(input)}")
  timed():
    println(s"Part 2: ${Day6.part2(input, Position(47, 30), Position(29, 59), Position(56, 35), 2026)}")

