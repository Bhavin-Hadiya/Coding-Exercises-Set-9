import java.util.*;

public class CE pr91 {
    public static void main(String[] args) {
        ArrayList<Integer> marks = new ArrayList<>();

        marks.add(75);
        marks.add(88);
        marks.add(62);
        marks.add(90);
        marks.add(55);

        for (int m : marks) {
            System.out.println(m);
        }

        int max = Collections.max(marks);
        int min = Collections.min(marks);

        System.out.println(max);
        System.out.println(min);
    }
}