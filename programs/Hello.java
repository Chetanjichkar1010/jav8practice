package programs;

public class Hello {

	public static void main(String[] args) {
		System.out.println("Hello");
        int num = 123;
        String strNum = String.valueOf(num); // Converts int to String "123"
        System.out.println("String representation of int: " + strNum);

        double price = 99.99;
        String strPrice = String.valueOf(price); // Converts double to String "99.99"
        System.out.println("String representation of double: " + strPrice);

	}

}
