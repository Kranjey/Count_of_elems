import java.util.Map;

public class Main {
    public static void main(String[] args) {
        String[] stringArray = {"apple", "banana", "apple", "orange", "banana", "apple"};
        Map<String, Integer> stringCount = Counter.countElements(stringArray);
        System.out.println(stringCount); // {orange=1, banana=2, apple=3}
        Integer[] intArray = {1, 2, 3, 1, 2, 1, 4, 5};
        Map<Integer, Integer> intCount = Counter.countElements(intArray);
        System.out.println(intCount); // {1=3, 2=2, 3=1, 4=1, 5=1}
    }
}