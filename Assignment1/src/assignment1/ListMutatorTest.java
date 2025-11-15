package assignment1;


import org.junit.Test;
import static org.junit.Assert.*;
import java.util.List;
import java.util.ArrayList;

public class ListMutatorTest {

	private final int EXPECTED_INCREASE_SALARY_SUM = 42118;
	private final ArrayList<Employee> dataSet() {
		/* Create a data set of at least 10 employees with varying ages and salaries
		 * to be used in testing the ListMutator implementation.
		 */
		ArrayList<Employee> dataSet =  new ArrayList<Employee>();

		dataSet.add(new Employee("John Doe", 41, 3000));
		dataSet.add(new Employee("Jane Smith", 35, 4000));
		dataSet.add(new Employee("Jim Brown", 50, 5000));
		dataSet.add(new Employee("Jake White", 28, 3500));
		dataSet.add(new Employee("Jill Black", 45, 4500));
		dataSet.add(new Employee("Jerry Green", 38, 3200));
		dataSet.add(new Employee("Janet Blue", 29, 3800));
		dataSet.add(new Employee("Jason Red", 55, 6000));
		dataSet.add(new Employee("Jasmine Yellow", 33, 4200));
		dataSet.add(new Employee("Jordan Purple", 48, 4800));

		return dataSet;
	}

	private void testListMutation(ListMutator<Employee> listMutator) {

      	List<Employee> employees = dataSet();
        Mutator<Employee> mutator = new IncreaseSalary();

		// Apply the mutation
		listMutator.listMutate(mutator, employees);

		int actualSum = 0;
		for (var emp: employees) {
			actualSum += emp.getSalary();
		}

		assertEquals(actualSum, EXPECTED_INCREASE_SALARY_SUM);
	}

	@Test
	public void testListMutationSequential() {
		ListMutator<Employee> seqListMutator = new ListMutatorSequential<>();
		testListMutation(seqListMutator);
	}
}
