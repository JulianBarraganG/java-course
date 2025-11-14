package assignment1;

public class LowerCaseName implements Mutator<Employee> {
	/**
	 * Convert the name of the Employee to lower case.
	 *
	 * @param employee The employee whose name is to be converted.
	 * 
	*/
	@Override
	public void mutate(Employee employee) {
		employee.setName(employee.getName().toLowerCase());
	}
}
