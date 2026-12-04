import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

// https://adventofcode.com/2026/day/3
class Day3 {
  
  int part1(String input) {
    throw new RuntimeException("not implemented");
  }

  int part2(String input) {
    throw new RuntimeException("not implemented");
  }

  void main() throws IOException {
    var input = Files.readString(Paths.get("input/day3.txt"));
    IO.println("Day3 part1: " + AOC.timed(() -> part1(input)));
    IO.println("Day3 part2: " + AOC.timed(() -> part2(input)));
  }
}
