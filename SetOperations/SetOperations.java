import java.util.HashSet;
import java.util.Set;

public class SetOperations {
    public static Set<Integer> union(Set<Integer> set1, Set<Integer> set2) {
        if (set1 == null || set2 == null) return null;

        Set<Integer> result = new HashSet<>();
        for (Integer s:set1) {
            result.add(s);
        }

        for (Integer s:set2) {
            if (!result.contains(s)) result.add(s);
        }

        return result;
    }

    public static Set<Integer> intersection(Set<Integer> set1, Set<Integer> set2) {
        if (set1 == null || set2 == null) return null;

        Set<Integer> result = new HashSet<>();
        Set<Integer> minSizeSet = set1.size() < set2.size() ? set1 : set2;
        Set<Integer> maxSizeSet = minSizeSet.equals(set1) ? set2 : set1;
        
        for (Integer s:minSizeSet) {
            if (maxSizeSet.contains(s)) result.add(s);
        }

        return result;
    }
}