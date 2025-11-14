package assignment1;

import java.util.Random;
import org.junit.Test;

import jdk.jfr.Timestamp;

import static org.junit.Assert.*;

public class CombinatorTest {
	private	Random random = new Random();

	private Employee genEmployee() {
		int randomInt = random.nextInt(1000);
		int randomAge = random.nextInt(20, 61);
		int randomSalary = random.nextInt(3000, 5000);
		String name = "John Doe" + randomInt;

		return new Employee(name, randomAge, randomSalary);
	}

	@Test
	public void testAssociativityAddSalary() {
		AddSalary combinator = new AddSalary();

		for (int i = 0; i < 1000; i++) {
			Employee emp1 = genEmployee();
			Employee emp2 = genEmployee();
			Employee emp3 = genEmployee();

			Integer x = combinator.get(emp1);
			Integer y = combinator.get(emp2);
			Integer z = combinator.get(emp3);

			Integer left = combinator.combine(combinator.combine(x, y), z);
			Integer right = combinator.combine(x, combinator.combine(y, z));

			assertEquals(left, right);
		}
	}
}
