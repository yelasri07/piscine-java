import java.util.stream.*;
import java.util.*;

public class StreamMap {
    public static Integer sumOfStringLength(Stream<String> s) {
        Integer[] sum = {0};

        s.forEach(ele -> {
            sum[0] += ele.length();
        });

        return sum[0];
    }

    public static List<String> upperCaseAllString(Stream<String> s) {
        return s.map(ele -> ele.toUpperCase()).collect(Collectors.toList());
    }
    
    public static Set<Integer> uniqIntValuesGreaterThan42(Stream<Double> s) {
        return s.filter(ele -> ele > 42).map(ele -> ele.intValue()).collect(Collectors.toSet());
    }
}