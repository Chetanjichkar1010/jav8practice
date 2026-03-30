package Java8;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FlatMap {
    public static void main(String[] args) {

        // Creating a List of List of Strings
        List<List<String>> names = Arrays.asList(
                Arrays.asList("Saket", "Trevor"),
                Arrays.asList("Michael"),
                Arrays.asList("Shawn", "Franklin"),
                Arrays.asList("Johnty", "Sean")
        );

        // Using flatMap to "flatten" the list and filter names starting with 'S'
      // collect into List<String>
        names.stream().flatMap(x->x.stream()).filter(x->x.startsWith("S")).forEach(System.out::println);
        List<String> words = Arrays.asList("hello", "world");
        words.stream().map(x->x.toUpperCase()).forEach(System.out::println);
        
        List<String> uniqueChars = words.stream()
            .map(word -> word.split(""))     // Stream<String[]>;
            .flatMap(Arrays::stream)         // Stream<String>
            .distinct()
            .collect(Collectors.toList());

        System.out.println(uniqueChars); // [h, e, l, o, w, r, d]
        List<List<String>> na=Arrays.asList(Arrays.asList("chetan","manu"),
        		Arrays.asList("abc","xyz"),Arrays.asList("iop","jkl"));
        
        na.stream().flatMap(x->x.stream()).forEach(System.out::println);
        List<String>k=na.stream().flatMap(x->x.stream()).flatMap(x->Arrays.stream(x.split(""))).collect(Collectors.toList());
        System.out.println(k);
       // na.stream().flatMap(List::stream)
        List<List<Integer>> numbers = Arrays.asList(
                Arrays.asList(1, 2, 3),
                Arrays.asList(4, 5, 6),
                Arrays.asList(7, 8, 9)
            );
        
        numbers.stream().flatMap(c->c.stream()).filter(x->x%2==0).forEach(System.out::println);

        numbers.stream().flatMap(List::stream).filter(x->x%2==0).forEach(System.out::println);
 
    }
}

