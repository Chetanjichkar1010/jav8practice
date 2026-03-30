package Java8;

interface Calculator{
	int add(int a,int b);
}
public class MethodReference {

	static int addNumber(int a,int b) {
		return a+b;
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Calculator calc=MethodReference :: addNumber;
		System.out.println(calc.add(5, 10));

	}

}
