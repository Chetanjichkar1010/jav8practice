package Java8;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collectors;

@FunctionalInterface
interface Lambda{
	
	public void print();
	
	
	
}
interface M{
	 int multiply(int a, int b);
}
interface Lambda1{
	
	 void print(String name);
	
	
	
}

public class Test {

	public static void main(String[] args) {
		Lambda l=()->System.out.println("Hi Lambda");
		l.print();
		
		Lambda1 l1=name->System.out.println("Hi Lambda  " +name);
		l1.print("chetan");
		
		M m=(a,b)->a*b;
		System.out.println(m.multiply(10,2));
		printMsg(msg->System.out.println(msg));
		List <Integer>numbers = Arrays.asList(1, 2, 2, 3); 
		numbers.stream()
	     .collect(Collectors.groupingBy(s -> s, Collectors.counting()))
	     .forEach((k, v) -> System.out.println(k+""+v));

		numbers.stream()
	    .collect(Collectors.groupingBy(s -> s, Collectors.counting()))
	    .entrySet()
	    .stream()
	    .filter(a -> a.getValue() > 1)
	    .forEach(entry -> System.out.println(entry.getKey()));	
		
		int arr[]= {4,6,7,2,1};
		Arrays.stream(arr).min();
		
		}
	public static void printMsg(Consumer msg) {
		msg.accept("hello consumer");
	}

}
