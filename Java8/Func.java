package Java8;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

interface FuncInterface {

	public int multiply(int a, int b);

}

public class Func {

	public static void main(String args[]) {

		FuncInterface total = (a, b) -> a * b;
// simple operation of multiplication of 'a' and 'b' 
		System.out.println("Result: " + total.multiply(30, 60));

		List<String> my = Arrays.asList("dd", "bbb", "c");

		Predicate<String> pr = s -> s.length() > 2;

		my.stream().filter(pr).forEach(System.out::println);
		my.stream().filter(s -> s.length() < 3).forEach(System.out::println);
		
		System.out.println("--------------------");

		my.stream().sorted().forEach(System.out::println);
		
		System.out.println("--------------------");
		
		List<String> my1=	my.stream().sorted((s1, s2) -> Integer.compare(s1.length(), s2.length())).collect(Collectors.toList());
		
		my.stream().sorted(Comparator.comparing(String::length).reversed()).collect(Collectors.toList());
	//	my.stream().map(String::toUpperCase).forEach(System.out::println);
	//	my.stream().map(String::toUpperCase).sorted(Comparator.comparing(String::length).reversed()).forEach(System.out::println);
		System.out.println("iiiiiiiiiiiiiiiiiiiiiiiiiii");
		my.stream().map(s->s.toUpperCase()).forEach(System.out::println);
		
		List<Integer> in = Arrays.asList(1, 2,3);
		in.stream().limit(1).forEach(System.out::println);
		
	}
}