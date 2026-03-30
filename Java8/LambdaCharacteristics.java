package Java8;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Random;
import java.util.Set;
import java.util.Spliterator;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class LambdaCharacteristics {
    public static void main(String[] args) {
        
        // 1. Lambda passed as parameter
    	
        // 2. Standalone behavior
        Runnable task = () -> System.out.println("Standalone method running!");
        //two ways
        new Thread(task).start();
        task.run();

    	//consumer example
        printMessage(msg -> System.out.println(msg));
        printMessage(msg ->{
        	String upper=msg.toLowerCase();
        	System.out.println("toLowerCase "+upper);
        });

        // 3 & 4. Type inference + Parentheses optional for single parameter
        Consumer<String> greet = name -> System.out.println("Hello " + name);
        greet.accept("Chetan");

        // 4 & 5. Multiple parameters + Multiple statements with braces
        //BiFunction example
        BiFunction<Integer, Integer, Integer> add = (a, b) -> {
            int result = a + b;
            System.out.println("Adding: " + result);
            return result;
        };
        add.apply(5, 10);
        
        BiFunction<Integer, Integer, Integer> add1=(a,b)->a+b;
        System.out.println(add1.apply(5, 10));
        
        
        //optional example
        Optional<String> name = Optional.ofNullable(null);

        
        String upper = name.map(String::toUpperCase)
                           .orElse("UNKNOWN");
        
        Optional<String> name1 = Optional.ofNullable("chetan");
        System.out.println("Hello ------------------------" );

        name1.stream().map(String::toUpperCase).forEach(System.out::println);
        String upper1 = name1.map(x->x.toUpperCase()).get();
        System.out.println(upper1);
        name.ifPresentOrElse(value->System.out.println(value.toUpperCase()), ()->System.out.println("not present"));
        
        Optional<String> opt2 = Optional.ofNullable(null);
        System.out.println(opt2); 

        List<Integer> names=List.of(1,2,10);
        names.stream().map(String::valueOf).forEach(System.out::println);
        
        List<String> na=List.of("cj","mk","bk");
        na.stream().filter(s->s.charAt(0)=='c').forEach(System.out::println);
        
        List<Integer> numbers = List.of(10, 20, 30, 40, 50, 60);
        numbers.stream().sorted();
        numbers.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);
        numbers.stream().limit(3).forEach(System.out::println);
        numbers.stream().skip(4).forEach(System.out::println);
        
        numbers.stream().map(x->x+x).forEach(System.out::println);;
        
        numbers.stream().sorted().forEach(System.out::println);
        numbers.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);
        
        
        Random random=new Random();
        random.ints(5, 90, 100).forEach(System.out::println);
        random.ints().limit(5).forEach(System.out::println);
        int a[]= {1,2,3,4};
        Arrays.stream(a).sorted().forEach(System.out::println);
        Arrays.stream(a).sorted().forEach(System.out::println);
        Arrays.stream(a)
        .boxed()                          // convert int → Integer
        .sorted(Comparator.reverseOrder()) // works with Comparator
        .forEach(System.out::println);
        System.out.println("Hello ------------------------" );
       int p= numbers.stream().mapToInt(x->x).sum();
       int pp=numbers.stream().reduce(0,Integer::sum);
       
       System.out.println("sum p "+ p+" sum pp " +pp);
       
       double avg=Arrays.stream(a).map(x->x*x).filter(x->x>5).average().getAsDouble();
       
       System.out.println("avg   "+avg);
       
       
       List<String> nam = List.of("A", "B", "C", "D", "E", "F");
       Spliterator<String> sp1 = nam.spliterator();
       Spliterator<String> sp2 = sp1.trySplit(); // split into two halves

       System.out.println("First half:");
       sp1.forEachRemaining(System.out::println);

       System.out.println("Second half:");
       sp2.forEachRemaining(System.out::println);
       
       Iterator<String> itr=nam.iterator();
       while(itr.hasNext()) {
    	   System.out.println(itr.next());
       }
       List<Integer> numbers2 = List.of(10, 20, 30, 40, 50, 60,20,30);
       int m1= numbers2.stream().reduce(Integer.MIN_VALUE,Integer::min);
       int mx= numbers2.stream().reduce(0,Integer::max);
       numbers2.stream().mapToInt(x->x).sum();
       m1= numbers2.stream().mapToInt(x->x).min().orElse(-1);
       numbers2.parallelStream().distinct();
       
       
       System.out.println("m1:"+m1);
       System.out.println("m1:"+mx);
       
      // numbers2.stream().distinct().forEach(System.out::println);
      Set s= numbers2.stream().collect(Collectors.toSet());
      s.stream().forEach(System.out::println);
      
      
      List<String> list = new ArrayList<String>(); 
      list.add("Saket"); 
      list.add("Saurav"); 
      list.add("Softwaretestinghelp"); 
      list.add("Steve"); 
      
      list.stream().filter(x->x.length()>5).forEach(System.out::println);
      
      
      int[] numbers1 = {5, 2, 9, 1, 7};
      int sum1= Arrays.stream(numbers1).sum();
      Arrays.stream(numbers1).map(s1->s1+s1);
      Arrays.stream(numbers1).reduce(0,Integer::sum);
      // Step 1: Sort the array
      Arrays.sort(numbers1);  // sorts in ascending order

      // Step 2: Convert the sorted array into a Stream
      IntStream numberStream = Arrays.stream(numbers1);

      // Step 3: Print the elements of the Stream
      numberStream.forEach(System.out::println);
      Integer[] arr = new Integer[] { 100, 100, 9, 8, 200 }; 
      Double h=Arrays.stream(arr).map(x->x*2).filter(x->x>100).mapToDouble(x->x).average().getAsDouble();
      System.out.println(h);
     int e= Arrays.stream(arr).sorted(Comparator.reverseOrder()).distinct().skip(2-1).findFirst().orElse(null);
      System.out.println("eeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeee"+e);
      //infinite loop
     // Stream.iterate(0, x->x+1).forEach(System.out::println);
      System.out.println("................");
      int[] numbers21 = {5, 2, 9, 1, 7};
      Arrays.stream(numbers21).boxed().map(String::valueOf).flatMap(b->b.chars().mapToObj(c->(char)c)).forEach(System.out::println);
      Arrays.stream(numbers21).peek(System.out::println).map(x->x*2).forEach(System.out::println);
      //97521
      int j =2;
      Arrays.stream(numbers21).sorted();
        
      System.out.println(".......toMap.........");
      List<String> list2 = new ArrayList<String>(); 
      list2.add("Saket"); 
      list2.add("Maurav"); 
      list2.add("Softwaretestinghelp"); 
      list2.add("Steve"); 
      list2.add("Steve");
    //  list2.parallelStream().collect(Collectors.toMap(x->x, String::length)).forEach((k,v)->System.out.println("key  "+k +"  value "+v));
      Map<String,Integer> va=list2.parallelStream().collect(Collectors.toMap(x->x, String::length,(oldVal, newVal) -> oldVal));
      System.out.println(va);
      Map<Character,Integer> va2=list2.stream().collect(Collectors.toMap(s4->s4.charAt(0), j1->j1.length(),(a1,b)->b));
      System.out.println(va2);
      Map<Character, Long> count6=  list2.stream().flatMap(str -> str.chars().mapToObj(c -> (char) c)).collect(Collectors.groupingBy(c -> c, Collectors.counting()));
      List<List<Integer>> lists20 = Arrays.asList(Arrays.asList(1, 2), Arrays.asList(3, 4));

//      lists20.stream().flatMap(List::stream).forEach(System.out::println); // 1, 2, 3, 4
//      lists20.stream().flatMap(x->x.stream()).forEach(System.out::println);
//      lists20.stream().forEach(System.out::println);
   //   Arrays.stream(numbers21).boxed().map(String::valueOf).flatMap(b->b.chars().mapToObj(c->(char)c)).forEach(System.out::println);
      Map<Integer, Long> count=numbers2.stream().collect(Collectors.groupingBy(v->v, Collectors.counting()));
    //  System.out.println(count);
    //  System.out.println(count6);
      
      List<String> names9 = Arrays.asList("Alice", "Bob", "Anna"); 
      Map<Character,List<String>>grouped= names9.stream().collect(Collectors.groupingBy(n-> n.charAt(0), Collectors.toList())); 
      System.out.println(grouped); 
      List<String> names89 = List.of("Alice", "Alex", "Bob", "Bobby");
      Map<Character,List<Integer>> jo= names89.stream().collect(Collectors.groupingBy(s8->s8.charAt(0),Collectors.mapping(w->w.length(),Collectors.toList())));
       System.out.println(jo);
       List<String> words = List.of("cat", "dog", "ball", "fan", "rat");
       words.stream().map(e5->e5.toUpperCase());
       Map<Integer,Map<String,String>> joh;
       joh= words.stream().collect(Collectors.groupingBy(xp->xp.length(),Collectors.toMap(u->u, z->z.toUpperCase())));
       System.out.println(joh);
       List<String> list54= List.of("Aqw", "Bc", "C");
       list54.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);
       list54.stream()
       .map(String::length).forEach(System.out::println);
       

       String input = "swiss";
       input.chars().mapToObj(g->(char)g).filter(op->input.indexOf(op)==input.lastIndexOf(op)).findFirst() .orElse(null);
       Arrays.stream(input.split("")).filter(op->input.indexOf(op)==input.lastIndexOf(op)).findFirst() .orElse(null);
     System.out.println(List.of(1, 2, 3)
 	        .stream()
 	        .reduce(0,Integer::sum));   
     list54.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);
     list54.stream().sorted(Comparator.comparing(String::length).reversed()).forEach(System.out::println);
     List<String> items = List.of("apple", "banana", "apple", "orange", "banana","pinaples");
     items.stream().collect(Collectors.groupingBy(s34->s34,Collectors.counting())).entrySet().forEach(System.out::println);
     List<Integer> num = List.of(1,2, 3, 4, 5,2, 3);
     num.stream().collect(Collectors.groupingBy(cp->cp,Collectors.counting())).entrySet().stream().filter(a6->a6.getValue()>1).forEach(entry->System.out.println(entry.getKey()));
     items.stream().filter(s8->s8.startsWith("a")).forEach(System.out::println);
     String lon=items.stream().sorted(Comparator.comparingInt(String::length).reversed()).findFirst().orElse("NA");
     System.out.println("longest string  "+lon);
     Map.Entry<String, Integer> longest;
// items.stream().collect(Collectors.toMap(s6-> s6,String::length)).entrySet().stream().max(Map.Entry.comparingByValue()).orElse(null);
  //   System.out.println(longest.getKey() + " => " + longest.getValue());   
     List<Integer> list1 = List.of(1, 2, 3,4); 
     List<Integer> list3 = List.of(3, 4, 5,6);
     list3.stream().mapToInt(e7->e7).sum();
    List<Integer> common= list1.stream() 
    		 .filter(list3::contains)
    		 .collect(Collectors.toList()); 
    		 System.out.println(common); //Output:[3,4]  
    		 int n=2;
    		 list1.stream().sorted(Comparator.reverseOrder()).skip(n-1)	.findFirst().ifPresent(System.out::println);	
    		 String s1= "sssssHiiiii";
    		 Character result=s1.chars().mapToObj(b->(char)b).collect(Collectors.groupingBy(al->al,LinkedHashMap::new,Collectors.counting())).entrySet().stream().filter(qa->qa.getValue()==1).map(Map.Entry::getKey)
    	      .findFirst()
    	      .orElseThrow();
    		 s1.chars().mapToObj(b->(char)b).collect(Collectors.groupingBy(ap->ap,Collectors.counting())).forEach((k,v)->System.out.println(k+"   "+v));
 
  
    
    			numbers.stream()
    		    .collect(Collectors.groupingBy(s0 -> s0, Collectors.counting()))
    		    .entrySet()
    		    .stream()
    		    .filter(a0 -> a0.getValue() > 1)
    		    .forEach(entry -> System.out.println(entry.getKey()));	
    }
    

    public static void printMessage(Consumer<String> consumer) {
        consumer.accept("Lambda passed to method!");
    }
}
