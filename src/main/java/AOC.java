import java.time.Duration;
import java.util.function.Supplier;

class AOC {
  static <T> ElapsedTime<T> timed(Supplier<T> supplier) {
    var start = System.nanoTime();
    var result = supplier.get();
    return new ElapsedTime<>(result, Duration.ofNanos(System.nanoTime() - start));
  }
}

record ElapsedTime<T>(T value, Duration duration) {}
