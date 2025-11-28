import org.junit.Test;
import static org.junit.Assert.*;

/**Test class for the Variable class
  * 
  * @author Deethya Makonahalli
  */
public class VariableTest {
    
  
  //Testing whether the method returns the String x when called on an instance of Variable
    @Test
    public void testToString() {
        Variable variable = new Variable();
        assertEquals("x", variable.toString());
    }

    
   //Test whether the equals method returns true when two variables are compared 
   public void testEquals() {
        Variable variable1 = new Variable();
        Variable variable2 = new Variable();
        String nonVariable = "x";
        
        // Test if variable1 equals itself
        assertTrue(variable1.equals(variable1));
        
        // Test if variable1 equals variable2
        assertTrue(variable1.equals(variable2));
        assertTrue(variable2.equals(variable1));
        
        // Test if variable1 does not equal a non-variable object
        assertFalse(variable1.equals(nonVariable));
    }
    
    
    //Test whether the inputed value of x is returned 
    public void testValueForZeroInput() {
        Variable variable = new Variable();
        variable.value(); // This should throw UnsupportedOperationException
    }

    
    //Test for Middle
    @Test
    public void testValueForMiddleInputs() {
        Variable variable = new Variable();
        double result = variable.value(5.0);

        assertEquals(5.0, result, 0.001);
    }

    
    //Test for Many
    @Test
    public void testValueForManyInputs() {
        Variable variable = new Variable();
        double result = variable.value(10.0);

        assertEquals(10.0, result, 0.001);
    }

    
    //Test whether the value 1 is returned when derivative is evaluated 
    @Test
    public void testDerivative() {
      
        //Create an instance of Variable 
        Variable variable = new Variable();
        
        //Call method
        Function derivative = variable.derivative();
        
        //Asserts that the return will be of type Number and equal to 1
        assertTrue(derivative instanceof Number);
        assertEquals(1.0, ((Number) derivative).value(), 0.001);
    }
}