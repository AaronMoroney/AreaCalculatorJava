package ie.atu.sw;
import java.util.Scanner;

public class AreaCalculator {
	//scanner object allows us to read in from a console
	private Scanner scanner;
	private boolean keepRunning = true;
	
	public AreaCalculator() {
		scanner = new Scanner(System.in);
		
		while (keepRunning == true) {
			init();
			processInput();
		}
	}
	
	public void calculateCircle() {
		System.out.println("Enter the radius>");
		String input = scanner.next();
		// floats aren't worth the hassle
		double radius = Double.parseDouble(input);
		// use java.lang.Math
		double area = Math.PI * (radius * radius);
		System.out.println("Area:" + area);
		
	}
	
	public void calculateTriangle() {
		// height
		System.out.println("Enter the height>");
		String input = scanner.next();
		double height = Double.parseDouble(input);
		
		//base
		System.out.println("Enter the base>");
		String inputBase = scanner.next();
		double width = Double.parseDouble(inputBase);
		
		// result
		double areaTriangle =  height * (width / 2.0d);
		System.out.println("area of triangle:" + areaTriangle);
	}
	
	private void processInput() {
		// blocking method call - programme will hang until we input something
		String option = scanner.next();
		int choice = Integer.parseInt(option);
		
		// process the users input
		switch(choice) {
			case 1		-> calculateCircle();
			case 2		-> calculateTriangle();
			case 3		-> keepRunning = false;
			default 	-> System.out.println("invalid selection");
		}
	}
	
	private void init() {
		System.out.println("-------------------------------------");
		System.out.println("\tSimple Area Calculator");
		System.out.println("-------------------------------------");
		System.out.println("(1) Area of circle");
		System.out.println("(2) Area of triangle");
		System.out.println("(3) Quit");
		System.out.println("Select [1-3]>");
	}
	
	// main method
	public static void main(String[] args) {
		new AreaCalculator();
	}
}
