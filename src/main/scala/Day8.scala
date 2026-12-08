package day8

import scala.io.Source
import aoc.timed
import scala.annotation.tailrec

// https://adventofcode.com/2026/day/8
object Day8:

  case class Params(seed: String, start: Int, length: Int):
    val total = start + length - 1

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
  
  // see: https://en.wikipedia.org/wiki/Triangular_number
  def previousBlocks(step: Long): Long = 
    step * (step - 1) / 2
  def totalBlocks(step: Long): Long = 
    step * (step + 1) / 2
  def blockStart(seedLength: Long, step: Long): Long = 
    seedLength + previousBlocks(step) + 1
  def blockEnd(seedLength: Long, step: Long): Long = 
    seedLength + totalBlocks(step)

  def findHigh(n: Long, index: Long): Long =
    var high = 1L
    while blockEnd(n, high) < index do
      high *= 2
    high
  
  def findStep(n: Long, index: Long, high: Long): Long = 
    var low = 1L
    var current = high
    while low < current do
      val mid = (low + current) / 2
      if blockEnd(n, mid) >= index then
        current = mid
      else
        low = mid + 1
    low

  def calculatePrevious(n: Long, index: Long, step: Long): Long =
    val offset = index - blockStart(n, step)
    2 * step - 1 - offset

  def charAt(seed: String, position: Long): Char =
    val n = seed.length.toLong

    @tailrec
    def loop(index: Long): Char =
      if index <= n then
        seed((index - 1).toInt)
      else
        val high = findHigh(n, index)
        val step = findStep(n, index, high)
        loop(calculatePrevious(n, index, step))

    loop(position)

  def password(seed: String, start: Long, length: Int): String = 
    (0 until length)
      .map(i => charAt(seed, start + i))
      .mkString

  def part2(input: String): String =
    val params = parse(input)
    val start = params.start.toLong + 100_000_000_000_000L
    password(params.seed, start, params.length)

@main def main: Unit =
  val input = Source.fromFile("input/day8.txt").getLines().mkString("\n")
  timed():
    println(s"Part 1: ${Day8.part1(input)}")
  timed():
    println(s"Part 2: ${Day8.part2(input)}")

