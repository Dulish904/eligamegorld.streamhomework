import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class CoupleName {
    public static String namesCoupleToString(List<String> names) {
        return names.stream()
                .filter(name -> ((int) name.charAt(0))%2 == 1)
                .sorted()
                .collect(Collectors.joining(" "));
    }

    public static List<String> namesToUpper(List<String> names) {
        return names.stream()
                .map(String::toUpperCase)
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());
    }

}
