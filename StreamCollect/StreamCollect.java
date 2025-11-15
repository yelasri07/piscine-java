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
        Map<Integer, Optional<Integer>> result = new HashMap<>();

        s.forEach(ele -> {
            Integer key = ele % 4;
            if (result.containsKey(key)) {
                if (ele > result.get(key).get()) result.put(key, Optional.of(ele));
                return;
            }

            result.put(key, Optional.of(ele));
        });

        return result;
    }

    public static String orderAndConcatWithSharp(Stream<String> s) {
        String result = "##{";
        List<String> words = s.map(ele -> {
            return ele;
        }).collect(Collectors.toList());

        Collections.sort(words);

        result += String.join(" # ", words) + "}";

        return result;
    }
}