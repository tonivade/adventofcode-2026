import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

// https://adventofcode.com/2026/day/5
class Day5 {
  
  int part1(String input) {
    throw new RuntimeException("not implemented");
  }

  int part2(String input) {
    throw new RuntimeException("not implemented");
  }

  void main() throws IOException {
    var input = Files.readString(Paths.get("input/day5.txt"));
    IO.println("Day5 part1: " + AOC.timed(() -> part1(input)));
    IO.println("Day5 part2: " + AOC.timed(() -> part2(input)));
  }
}
