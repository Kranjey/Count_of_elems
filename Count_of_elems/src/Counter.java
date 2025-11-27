import java.util.HashMap;
import java.util.Map;

public class Counter {
    public static <T> Map<T, Integer> countElements(T[] array) {
        Map<T, Integer> countMap = new HashMap<>();

        for (T element : array) {
            countMap.put(element, countMap.getOrDefault(element, 0) + 1);
        }

        return countMap;
    }
}
