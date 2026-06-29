package Task1;

abstract class Appliance{
	abstract void start();
}

public class WashingMachine {
	void start() {
		System.out.println("Washing machine Started");
	}
	public static void main(String[] args) {
		WashingMachine w = new WashingMachine();
		w.start();
	}

}
