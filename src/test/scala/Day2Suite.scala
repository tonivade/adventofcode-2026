package day2

import Day2._

class Day2Suite extends munit.FunSuite:

  val waypoints = "roygbv"

  test("Day2 part1"):
    assertEquals(part1(waypoints, "obbvb"), 16)
    assertEquals(part1(waypoints, "roygbv"), 11)
    assertEquals(part1(waypoints, "vbgyor"), 30)
    assertEquals(part1(waypoints, "vvvvvv"), 35)

  test("Day2 part2".ignore):
    assertEquals(part2(waypoints, "rybryb"), 32)
    assertEquals(part2(waypoints, "vrvbvg"), 33)
    assertEquals(part2(waypoints, "groovyyoyo"), 55)
    assertEquals(part2(waypoints, "roygbvroygbvroygbv"), 103)

