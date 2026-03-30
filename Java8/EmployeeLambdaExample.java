package Java8;

import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class EmployeeLambdaExample {
    public static void main(String[] args) {
    	List<Employee> employees = Arrays.asList(
    		    new Employee(1, "Alice", 50000, "HR"),
    		    new Employee(2, "Bob", 60000, "IT"),
    		    new Employee(3, "Charlie", 40000, "HR"),
    		    new Employee(4, "David", 70000, "IT"),
    		    new Employee(5, "Eve", 55000, "Finance"),
    		    new Employee(6, "Frank", 45000, "Finance")
    		);
    	employees.stream()
        .sorted(Comparator.comparing(Employee::getId).reversed())
        .forEach(System.out::println);

    	employees.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.summingDouble(Employee::getSalary))).entrySet().forEach(System.out::println);
    Map<String,Double> mk=	employees.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.summingDouble(Employee::getSalary)));
    System.out.println(mk);

        employees.stream().sorted(Comparator.comparing(Employee::getName).thenComparing(Employee::getId).thenComparing(Employee::getSalary).reversed()).forEach(System.out::println);
        employees.stream()
        .sorted(Comparator.comparing(Employee::getName));
        employees.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).forEach(System.out::println);
        
        List<Integer>  sum= Arrays.asList(5,-2,20,30,40);
       OptionalInt miin= sum.stream().mapToInt(a->a).min();
       
       System.out.println("max number"+miin);
        
        Optional<Integer> min = sum.stream().min(Comparator.naturalOrder());
        System.out.println("min number"+min);
        
        int mx= sum.stream().reduce(0,Integer::min);
        
        System.out.println("max number"+mx);
        System.out.println("To square list of number");
        
        OptionalDouble avg=sum.stream().mapToInt(a->a*a).filter(a->a>100).average();
        
        System.out.println("To Print sum");
       //.mapToInt(Integer::intValue) converts each Integer to primitive int.
        //.boxed() converts primitive streams like IntStream back to Stream<Integer>.
        //.boxed() is for going from primitive streams to object streams.

       // .mapToInt() is for going from object streams to primitive streams.
      int suumm= sum.stream().mapToInt(a->a).sum();
      int suummm= sum.stream().reduce(0,Integer::sum);
      System.out.println("To Print sum"+suummm);
       
        System.out.println("To Print Random number");
        
        
        Random random =new Random();
        random.ints(1,10).limit(5).distinct().sorted().forEach(System.out::println);
        random.ints(10,20).limit(5).boxed().sorted((a,b)->a.compareTo(b)).forEach(System.out::println);
        random.ints(20,30).limit(5).boxed().sorted(Comparator.reverseOrder()).forEach(System.out::println);
        
        
        
        System.out.println("Filter employees with salary > 50000");
        // Filter employees with salary > 50000
        employees.stream().filter(i->i.getSalary()>50000).map(i->i.getName()).limit(2).forEach(System.out::println);
        
        employees.stream().sorted(Comparator.comparing(Employee::getName))
        .forEach(System.out::println);
       
        
        List<Employee>ert=employees.stream().filter(i->i.getSalary()>50000).limit(5).collect(Collectors.toList());
        
        System.out.println("Employees with salary > 50000:");
        List<Employee> highEarners = employees.stream()
            .filter(e -> e.getSalary() > 50000)
            .collect(Collectors.toList());
        highEarners.forEach(System.out::println);

        // Sort employees by name
        System.out.println("\nEmployees sorted by name:");
        List<Employee> sortedByName = employees.stream()
            .sorted((e1, e2) -> e1.getName().compareTo(e2.getName()))
            .collect(Collectors.toList());
        sortedByName.forEach(System.out::println);

        employees.stream().sorted(Comparator.comparing(Employee::getName)).forEach(System.out::println);;
        // Increase salary by 10% for all employees
        System.out.println("\nEmployees with increased salary:");
        employees.stream() .map(e -> new Employee(e.getId(), e.getName(),e.getSalary() * 1.10, e.getDepartment())) .forEach(System.out::println);
        System.out.println("8888888888888888888888888888888");   
        employees.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).map(m->m.getName()).forEach(System.out::println);

        
        
    }
}
