package assignment1;

public class AddSalary implements Combinator<Employee, Integer> {
	/**
	 * 
	 */
	@Override
	public Integer neutral() {
		return 0;
	}

	@Override
	public Integer combine(Integer x, Integer y) {
		return x + y;
	}

	@Override
	public Integer get(Employee employee) {
		return employee.getSalary();
	}


}
