package assignment1;

import org.junit.Test;
import static org.junit.Assert.*;
import java.util.Random;

public class CombinatorTest {
    private final Random random = new Random();
    private static final int TEST_ITERATIONS = 1000;
    
    private Employee genEmployee() {
        int randomInt = random.nextInt(1000);
        int randomAge = random.nextInt(20, 61);        // 20 to 60 inclusive
        int randomSalary = random.nextInt(3000, 5001); // 3000 to 5000 inclusive
        String name = "John Doe" + randomInt;
        return new Employee(name, randomAge, randomSalary);
    }
    
    @Test
    public void testAddSalaryAssociativity() {
        var combinator = new AddSalary();
        
        for (int i = 0; i < TEST_ITERATIONS; i++) {
            int x = combinator.get(genEmployee());
            int y = combinator.get(genEmployee());
            int z = combinator.get(genEmployee());
            
            // Test: combine(combine(x,y),z) = combine(x,combine(y,z))
            int left = combinator.combine(combinator.combine(x, y), z);
            int right = combinator.combine(x, combinator.combine(y, z));
            
            assertEquals(left, right);
        }
    }
    
    @Test
    public void testAddSalaryNeutrality() {
        var combinator = new AddSalary();
        int neutral = combinator.neutral();

        for (int i = 0; i < TEST_ITERATIONS; i++) {
            Integer x = combinator.get(genEmployee());
            
            // Test: combine(x, neutral) = x = combine(neutral, x)
            assertEquals(x, combinator.combine(x, neutral));
            assertEquals(x, combinator.combine(neutral, x));
        }
    }
    
    @Test
    public void testLongestNameAssociativity() {
        var combinator = new LongestName();
        
        for (int i = 0; i < TEST_ITERATIONS; i++) {
            String x = combinator.get(genEmployee());
            String y = combinator.get(genEmployee());
            String z = combinator.get(genEmployee());
            
            // Test: combine(combine(x,y),z) = combine(x,combine(y,z))
            String left = combinator.combine(combinator.combine(x, y), z);
            String right = combinator.combine(x, combinator.combine(y, z));
            
            assertEquals(left, right);
        }
    }
    
    @Test
    public void testLongestNameNeutrality() {
        var combinator = new LongestName();
        String neutral = combinator.neutral();

		// Edge case: single character name
		Employee shortEmp = new Employee("A", 30, 4000);
		String shortName = combinator.get(shortEmp);
		assertEquals(shortName, combinator.combine(shortName, neutral));
		assertEquals(shortName, combinator.combine(neutral, shortName));
        
        for (int i = 0; i < TEST_ITERATIONS; i++) {
            String x = combinator.get(genEmployee());
            
            // Test: combine(x, neutral) = x = combine(neutral, x)
            assertEquals(x, combinator.combine(x, neutral));
            assertEquals(x, combinator.combine(neutral, x));
        }
    }
}
