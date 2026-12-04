package day3

import Day3._

class Day3Suite extends munit.FunSuite:

  val input = """""".stripMargin

  test("Day3 part1 one square"):
    assertEquals(part1("""
   |#...#
   |.....
   |.....
   |.....
   |#...#""".stripMargin), 1)
    assertEquals(part1("""
   |.#..#
   |.....
   |.....
   |.#..#
   |.....""".stripMargin), 1)
    assertEquals(part1("""
   |.....
   |.....
   |.##..
   |.##..
   |.....""".stripMargin), 1)
    assertEquals(part1("""
   |#.###
   |.##.#
   |##.##
   |.#.#.
   |.##.#""".stripMargin), 1)

  test("Day3 part1 two squares"):
    assertEquals(part1("""
   |#..#
   |.##.
   |.##.
   |#..#""".stripMargin), 2)
    assertEquals(part1("""
   |#...#
   |.....
   |..#.#
   |.....
   |#.#.#""".stripMargin), 2)
    assertEquals(part1("""
   |#...#..
   |.......
   |..#...#
   |.......
   |#...#..
   |.......
   |..#...#""".stripMargin), 2)
    assertEquals(part1("""
   |.##..
   |.##.#
   |.....
   |#.##.
   |..##.""".stripMargin), 2)

  test("Day3 part1 more squares"):
    assertEquals(part1("""
   |#.#.#
   |.....
   |#.#.#
   |.....
   |#.#.#""".stripMargin), 5)
    assertEquals(part1("""
   |#####
   |#####
   |#####
   |#####
   |#####""".stripMargin), 30)

  test("Day3 part2"):
    assertEquals(part2("""
   |#...#
   |.....
   |.....
   |.....
   |#...#"""), 1)
    assertEquals(part2("""
   |.#...
   |....#
   |.....
   |#....
   |...#."""), 1)
    assertEquals(part2("""
   |..#..
   |.....
   |#...#
   |.....
   |..#.."""), 1)
    assertEquals(part2("""
   |....#..
   |.......
   |#......
   |.......
   |......#
   |.......
   |..#...."""), 1)
    assertEquals(part2("""
   |#..#..#
   |.......
   |.......
   |#..#..#
   |.......
   |.......
   |#..#..#"""), 6)
    assertEquals(part2("""
   |..#....
   |....#..
   |.#....#
   |...#...
   |#....#.
   |..#....
   |....#.."""), 6)
    assertEquals(part2("""
   |#.###
   |.##.#
   |##.##
   |.#.#.
   |.##.#"""), 5)
    assertEquals(part2("""
   |#######
   |#######
   |#######
   |#######
   |#######
   |#######
   |#######"""), 196)

