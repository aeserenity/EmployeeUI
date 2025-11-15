public abstract class Bank {

	/**
	 * Return the rate of interest (as percent) for this bank.
	 */
	public abstract float getRateOfInterest();

	/**
	 * Simple factory to create a Bank implementation by name.
	 * Recognized names: "SBI", "ICICI", "AXIS" (case-sensitive).
	 */
	public static Bank createBank(String name) {
		if (name == null) throw new IllegalArgumentException("Bank name required");
		switch (name) {
			case "SBI": return new SBI();
			case "ICICI": return new ICICI();
			case "AXIS": return new AXIS();
			default: throw new IllegalArgumentException("Unknown bank: " + name);
		}
	}
}
