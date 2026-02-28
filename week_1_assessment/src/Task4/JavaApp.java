package Task4;

public class JavaApp {

	public static void execution() {
		 Machine m1 = new Machine(201, "CNC");
	     Machine m2 = new Machine(202, "Robotic Arm");

	     m1.displayMachine();
	     m2.displayMachine();

	     System.out.println("Total Machines: " + Machine.getMachineCount());

	}

}
