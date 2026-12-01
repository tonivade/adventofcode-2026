import static java.util.function.Function.identity;
import static java.util.stream.Collectors.groupingBy;
import static java.util.stream.Collectors.counting;
import static java.util.Comparator.comparing;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;

// https://adventofcode.com/2026/day/1
class Day1 {
  
  List<Integer> parse(String input) {
    return input.lines().collect(groupingBy(identity(), counting())).entrySet()
      .stream()
      .sorted(comparing(Map.Entry::getValue))
      .map(Map.Entry::getKey)
      .map(Integer::parseInt)
      .toList();
  }

  int part1(String input) {
    return parse(input).reversed()
      .subList(0, 3)
      .stream()
      .reduce(1, (a, b) -> a * b);
  }

  int part2(String input) {
    return parse(input)
      .subList(0, 3)
      .stream()
      .reduce(1, (a, b) -> a * b);
  }

  void main() throws IOException {
    var input = Files.readString(Paths.get("input/day1.txt"));
    IO.println("Day1 part1: " + AOC.timed(() -> part1(input)));
    IO.println("Day1 part2: " + AOC.timed(() -> part2(input)));
  }
}
