package day7

import Day7._
import aoc.Position

class Day7Suite extends munit.FunSuite:

  val input = """A is at 10606,13707
                |B is +17,-161 from A
                |C is -91,+60 from D
                |E is at 10379,13888
                |G is +0,-0 from H
                |SHOVEL is between F and C
                |F is at 9960,13817
                |D is between E and B""".stripMargin

  test("Day7 part1"):
    assertEquals(part1(input), Position(10185, 13797))

  test("Day7 part2".ignore):
    assertEquals(part2(input), 1)

