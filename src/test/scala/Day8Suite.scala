package day8

import Day8._

class Day8Suite extends munit.FunSuite:

  val input = """Seed: abcde
                |Password start: 60
                |Password length: 8""".stripMargin

  test("Day8 part1"):
    assertEquals(part1(input), "dceacbed")

  test("Day8 part2"):
    assertEquals(part2(input), "edebcaac")

