package assignment1;

public class IncreaseSalary implements Mutator<Employee> {
	/**
	 * If Employee older than 40, increase salary by age // 2
	 *
	 * @param employee The employee whose salary is to be increased.
	 * 
	*/
	@Override
	public void mutate(Employee employee){
		if (employee.getAge() > 40) {
			int salaryIncrease = employee.getAge() / 2;
			employee.setSalary(employee.getSalary() + salaryIncrease);
		}
	}
}
