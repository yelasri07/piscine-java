import java.util.*;

public class SortList {

    public static List<Integer> sort(List<Integer> list) {
        if (list == null) return null;
        List<Integer> result = new ArrayList<>(list);
        Collections.sort(result);
        return result;
    }

    public static List<Integer> sortReverse(List<Integer> list) {
        if (list == null) return null;
        List<Integer> result = new ArrayList<>(list);
        result.sort(Comparator.reverseOrder());
        return result;
    }
}