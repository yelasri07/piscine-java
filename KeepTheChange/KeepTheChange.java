import java.util.*;

public class KeepTheChange {
    public static List<Integer> computeChange(int amount, Set<Integer> coins) {
        List<Integer> result = new ArrayList<>();
        List<Integer> list = new ArrayList<>(coins);
        Collections.sort(list);
        Collections.reverse(list);
        
        int index = 0;
        int currentAmount = amount;
        while (currentAmount > 0) {
            // System.out.println(result);
            int coin = list.get(index);
            currentAmount -= coin;
            if (currentAmount >= 0) {
                amount = currentAmount;
                result.add(coin);
                continue;
            }

            if (currentAmount < 0) {
                currentAmount = amount;
                index++;
            }
        }

        return result;
    }
}