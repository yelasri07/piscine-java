import java.util.stream.*;
import java.util.*;

public class StreamCollect {
    public static Map<Character, List<String>> mapByFirstLetter(Stream<String> s) {
        Map<Character, List<String>> result = new HashMap<>();

        s.forEach(ele -> {
            Character key = ele.toUpperCase().charAt(0);
            if (result.containsKey(key)) {
                List<String> word = new ArrayList<>(result.get(key));
                word.add(ele);
                result.put(key, word);
                return;
            } 

            result.put(key, Arrays.asList(ele));
        });

        return result;
    }

    public static Map<Integer, Optional<Integer>> getMaxByModulo4(Stream<Integer> s) {
        // your code here
    }

    // public static String orderAndConcatWithSharp(Stream<String> s) {
    //     // your code here
    // }
}