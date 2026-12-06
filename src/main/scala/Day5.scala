package day5

import scala.io.Source
import aoc.timed
import scala.annotation.tailrec

// https://adventofcode.com/2026/day/5
object Day5:
  
  enum Button:
    def apply(x: Int): Int =
      val result = this match
        case A(num) => (x * 10) + num
        case StarA(num) => x * num
        case SlashA(num) => x / num
        case AtoB(from, to) => 
          x.toString().map:
              case ch if(ch == s"$from".charAt(0)) => s"$to".charAt(0)
              case ch => ch
            .toInt
        case Oct => (x.toOctalString).toInt
        case Bksp => x / 10
      if (result > 9999)
        x
      else
        result
    case A(num: Int)
    case StarA(num: Int)
    case SlashA(num: Int)
    case AtoB(from: Int, to: Int)
    case Oct
    case Bksp
  
  import Button.*

  def convert(str: String): Button =
    str match
      case s if (s.size == 1 && s.charAt(0).isDigit) => A(s.toInt)
      case s if (s.size == 4 && s.charAt(1) == '-' && s.charAt(2) == '>') => 
        AtoB(s.dropRight(3).toInt, s.drop(3).toInt)
      case s if (s.charAt(0) == '*') => StarA(s.drop(1).toInt)
      case s if (s.charAt(0) == '/') => SlashA(s.drop(1).toInt)
      case "oct" => Oct
      case "bksp" => Bksp

  def parse(input:String): List[Button] =
    input.split(" ")
      .map(_.drop(1))
      .map(_.dropRight(1))
      .map(convert)
      .toList

  def solve(buttons: List[Button]): Int =
    buttons.foldLeft(0):
      case (result, button) => button(result)

  def part1(input: String): Int = 
    val buttons = parse(input)
    val one = buttons.map(_(0)).distinct
    val two = buttons
      .flatMap(b => buttons.map(bb => List(b, bb)))
      .map(solve)
      .distinct
    val three = buttons
      .flatMap(b => buttons.map(bb => List(b, bb)))
      .flatMap(bs => buttons.map(bb => bs :+ bb))
      .map(solve)
      .distinct

    (one ++ two ++ three).distinct.sum

  def reachable(buttons: List[Button]): Set[Int] =
    @tailrec
    def loop(frontier: Set[Int], visited: Set[Int]): Set[Int] =
      if frontier.isEmpty then
        visited
      else
        val next =
          for
            value <- frontier
            button <- buttons
            result = button(value)
            if !visited.contains(result)
          yield result

        loop(next, visited ++ next)

    loop(Set(0), Set(0))

  def part2(input: String): Int = 
    val buttons = parse(input)
    reachable(buttons).sum

@main def main: Unit =
  val input = Source.fromFile("input/day5.txt").getLines().mkString("\n")
  timed():
    println(s"Part 1: ${Day5.part1(input)}")
  timed():
    println(s"Part 2: ${Day5.part2(input)}")

