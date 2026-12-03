package lab10one;

import java.util.HashMap;
import java.util.Map;

public class Application {
    static void main() {
        Map<String, Integer> grades = new HashMap<>();

        grades.put("Ivan", 6);
        grades.put("Maria", 6);

        System.out.println(grades.get("Ivan"));

        System.out.println(grades.containsKey("Maria"));

        System.out.println(grades.remove("Maria"));

        System.out.println(grades.containsKey("Maria"));

        System.out.println(grades.size());
    }
}



