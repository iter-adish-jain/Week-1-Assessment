package Task2;

public class JavaApp {
	public static void execution() {
		Developer dev = new Developer("Arjun", 201);
        Tester tester = new Tester("Meena", 202);

        dev.work();
        tester.work();
	}
}
