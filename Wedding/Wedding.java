import java.util.Set;
import java.util.Map;
import java.util.*;

public class Wedding {
    public static Map<String, String> createCouple(Set<String> first, Set<String> second) {
        List<String> firstList = new ArrayList<>(first);
        List<String> secondList = new ArrayList<>(second);

        Set<String> small = first.size() < second.size() ? first : second;
        Set<String> large = first.size() > second.size() ? first : second;

        Map<String, String> result = new HashMap<>(); 

        int index = 0;
        while (index < small.size()) {
            int randomIndex = (int) Math.round(Math.random() * (small.size() - 1));
            String key = firstList.get(randomIndex);
            String value = secondList.get(randomIndex);

            if (result.containsKey(key) || result.containsKey(value)) continue;

            result.put(key, value);
            index++;
        }
        

        return result;
    }   
}