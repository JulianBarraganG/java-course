package assignment1;

public class LongestName implements Combinator<Employee, String> {
	/**
	 *
	 */
	@Override
	public String neutral() {
		return "";
	}

	@Override 
	public String combine(String x, String y) {
		return (x.length() >= y.length()) ? x : y;
	}

	@Override
	public String get(Employee x) {
		return x.getName();
	}
}
