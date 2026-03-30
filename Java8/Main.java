package Java8;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List names = List.of("chetan", "amit", 1);

        // 1. Static Method Reference
        names.stream().map(String::valueOf).forEach(System.out::println);
        
      


      
    }

    void printName(String name) {
        System.out.println("Name: " + name);
    }
}
