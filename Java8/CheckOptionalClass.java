package Java8;
import java.util.Optional;

	 class Person {
	    private Optional<String> name;

	    public Person(String name) {
	        this.name = Optional.ofNullable(name);
	    }

	    public Optional<String> getName() {
	        return name;
	    }
	}

	public class CheckOptionalClass {
		
		

		
	    public static void main(String[] args) {
	        Person p = new Person("chetan");
	        p.getName().ifPresentOrElse( value -> System.out.println(value.toUpperCase()),
	                () -> System.out.println("Name not available"));
	        Optional<String> name = p.getName();
	        System.out.println("-----"+name);
	        
	        Optional<String> name1 = Optional.ofNullable(null);
	        String value = name1.orElse("Default");
	        System.out.println("0000"+name1);
	       
	        System.out.println("With userId 1:");
	        printUsername(1);

	        System.out.println("With userId 99:");
	        printUsername(99);
	    }

	    static Optional<String> getUsername(int userId) {
	        return Optional.ofNullable(fetchFromDB(userId));
	    }

	    static String fetchFromDB(int userId) {
	        if (userId == 1) return "Alice";
	        else return null;
	    }

	    static void printUsername(int userId) {
	        getUsername(userId).ifPresentOrElse(
	            name -> System.out.println("Welcome, " + name),
	            () -> System.out.println("No user found")
	        );
	        
	        String upperName = getUsername(1)
	        		.map(String::toUpperCase)
	        		.orElse("UNKNOWN");
	        System.out.println(upperName);
	        	        
	        String name = getUsername(1).orElseThrow(() -> new RuntimeException("User not found"));
	        System.out.println(name+"  chaman");
	        String username = getUsername(2).orElse("Guest");
	        System.out.println("Hello, " + username);

	    }
	    
	}

