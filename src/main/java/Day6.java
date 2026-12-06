import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

// https://adventofcode.com/2026/day/6
class Day6 {
  
  int part1(String input) {
    throw new RuntimeException("not implemented");
  }

  int part2(String input) {
    throw new RuntimeException("not implemented");
  }

  void main() throws IOException {
    var input = Files.readString(Paths.get("input/day6.txt"));
    IO.println("Day6 part1: " + AOC.timed(() -> part1(input)));
    IO.println("Day6 part2: " + AOC.timed(() -> part2(input)));
  }
}
