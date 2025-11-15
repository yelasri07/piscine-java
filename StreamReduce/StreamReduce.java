import java.util.stream.*;
import java.util.*;

public class StreamReduce {
    public static Integer sumAll(Stream<Integer> s) {
        return s.reduce(0, (ele1, ele2) -> ele1 + ele2);
    }

    public static Integer divideAndAddElements(Stream<Integer> s, int divider) {
        return s.map(ele -> ele / divider).reduce(0, (ele1, ele2) -> ele1 + ele2);
    }
}