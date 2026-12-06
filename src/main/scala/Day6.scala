package day6

import scala.io.Source
import aoc.timed
import scala.annotation.tailrec
import scala.collection.immutable.Queue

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
      .map(str => str.split("-"))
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

  def part2(input: String): Int = ???

@main def main: Unit =
  val input = Source.fromFile("input/day6.txt").getLines().mkString("\n")
  timed():
    println(s"Part 1: ${Day6.part1(input)}")
  timed():
    println(s"Part 2: ${Day6.part2(input)}")

