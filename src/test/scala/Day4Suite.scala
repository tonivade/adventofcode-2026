package day4

import Day4._

class Day4Suite extends munit.FunSuite:

  val input1 = """rgbrgbrgbr
                 |?rv
                 |o??v???y
                 |??bg?v??
                 |??b?????
                 |???""".stripMargin

  val input2 = """rro??
                 |?g
                 |?g???
                 |??r?????
                 |??g?
                 |??
                 |yy?v?o
                 |???v
                 |b?g??
                 |?y??v?or
                 |????r?o
                 |??
                 |?????
                 |?r??v?r""".stripMargin

  test("Day4 part1"):
    assertEquals(part1(input1), 16)

  test("Day4 part2"):
    assertEquals(part2(input2), 16)

