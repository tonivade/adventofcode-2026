package day4

import Day4._

class Day4Suite extends munit.FunSuite:

  val input = """rgbrgbrgbr
                |?rv
                |o??v???y
                |??bg?v??
                |??b?????
                |???""".stripMargin

  test("Day4 part1"):
    assertEquals(part1(input), 16)

  test("Day4 part2".ignore):
    assertEquals(part2(input), 1)

