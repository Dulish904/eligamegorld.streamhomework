import java.util.List;
import java.util.stream.Stream;


public class Main {
    public static void main(String[] args) {
        List<String> original = List.of("1. Ivan", "2. Peter", "3. Gosha", "4. Yarik");
        System.out.println(CoupleName.namesCoupleToString(original));
        System.out.println(CoupleName.namesToUpper(original));
        String[] numbers = {"1, 2, 3", "4, 5"};
        System.out.println(NumberToString.numberToStr(numbers));

        System.out.println("# RANDOMAIZER #");
        long a = 25214903917L;
        long c = 11L;
        long m = 1L << 48;

        Stream<Long> rand = NumberToString.randomaizer(0, a, c, m);
        rand.forEach(System.out::println);

        System.out.println("# ZIP #");
        Stream<Integer> s1 = Stream.of(1, 3, 5, 7);
        Stream<Integer> s2 = Stream.of(2, 4, 6);
        Stream<Integer> result = StreamMix.zip(s2, s1);
        result.forEach(System.out::println);
    }
}