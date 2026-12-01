package day1

import Day1._

class Day1Suite extends munit.FunSuite:

  val input = """57
                |57
                |55
                |57
                |76
                |78
                |57
                |45
                |43
                |78
                |43
                |76
                |43
                |78
                |57
                |45
                |57
                |76
                |43
                |43
                |76""".stripMargin

  test("Day1 part1"):
    assertEquals(part1(input), 186276)

  test("Day1 part2".ignore):
    assertEquals(part2(input), 1)

