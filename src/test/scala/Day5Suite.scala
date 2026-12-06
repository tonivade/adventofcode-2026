package day5

import Day5._

class Day5Suite extends munit.FunSuite:

  val input = "[9] [*9] [/2] [1->9] [oct] [bksp]"

  test("Day5 part1"):
    assertEquals(part1(input), 4268)

  test("Day5 part2"):
    assertEquals(part2(input), 35332647)

