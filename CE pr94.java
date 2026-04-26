import java.util.*;

public class CE pr94 {
    static <T> boolean searchElement(LinkedList<T> list, T key) {
        return list.contains(key);
    }

    public static void main(String[] args) {
        LinkedList<Integer> roll = new LinkedList<>();
        roll.add(1);
        roll.add(2);
        roll.add(3);

        LinkedList<String> names = new LinkedList<>();
        names.add("A");
        names.add("B");
        names.add("C");

        System.out.println(searchElement(roll, 2));
        System.out.println(searchElement(roll, 5));

        System.out.println(searchElement(names, "B"));
        System.out.println(searchElement(names, "X"));
    }
}