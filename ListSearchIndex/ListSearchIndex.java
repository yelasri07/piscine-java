import java.util.*;

public class ListSearchIndex {
    public static Integer findLastIndex(List<Integer> list, Integer value) {
        if (list == null) return null;
        int lastIdx = list.lastIndexOf(value);
        return lastIdx != -1 ? lastIdx : null; 
    }
    public static Integer findFirstIndex(List<Integer> list, Integer value) {
        if (list == null) return null;
        int Idx = list.indexOf(value);
        return Idx != -1 ? Idx : null; 
    }
    public static List<Integer> findAllIndexes(List<Integer> list, Integer value) {
        List<Integer> result = new ArrayList<>();

        if (list == null) return result;

        for (int i = 0 ; i < list.size(); i++) {
            if (list.get(i).equals(value)) result.add(i);
        }   

        return result;
    }
}