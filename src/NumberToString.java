import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class NumberToString {

    public static String numberToStr(String[] number) {
        return Arrays.stream(number)
                .map(n -> n.split(", "))
                .flatMap(Arrays::stream).distinct()
                .collect(Collectors.joining(", "));
    }

    public static Stream<Long> randomaizer(long seed, long a, long c, long m) {
        return Stream.iterate(seed,x -> (a * x + c) % m).limit(10).limit(11);
    }
}
