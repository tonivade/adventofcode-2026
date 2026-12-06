package day6

import Day6._
import aoc.Position

class Day6Suite extends munit.FunSuite:

  val input = """7-8
                |6-9,8
                |1-4,6
                |5-7,6,2
                |9-2,4
                |3-1
                |8-3""".stripMargin

  test("Day6 part1"):
    assertEquals(part1(input), 6)

  test("Day6 part2"):
    assertEquals(part2(input, Position(11, 20), Position(10, 22), Position(12, 20), 7), Position(12, 22))

