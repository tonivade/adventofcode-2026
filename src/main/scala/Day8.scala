package day8

import scala.io.Source
import aoc.timed
import scala.annotation.tailrec

// https://adventofcode.com/2026/day/8
object Day8:

  case class Params(seed: String, start: Int, length: Int):
    val total = start + length

  @tailrec
  def search(output: String, length: Int, step: Int = 1): String =
    if output.length >= length then output
    else
      search(output + output.drop(step - 1).take(step).reverse, length, step + 1)

  def parse(input: String): Params =
    val Array(seed, start, length) = input.split("\n").map(_.split(":")(1)).map(_.trim())
    Params(seed, start.toInt, length.toInt)

  def part1(input: String): String =
    val params = parse(input)
    val output = search(params.seed, params.total)
    output.drop(params.start - 1).take(params.length)

  def part2(input: String): Int = ???

@main def main: Unit =
  val input = Source.fromFile("input/day8.txt").getLines().mkString("\n")
  timed():
    println(s"Part 1: ${Day8.part1(input)}")
  timed():
    println(s"Part 2: ${Day8.part2(input)}")

