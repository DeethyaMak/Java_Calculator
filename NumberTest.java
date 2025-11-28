import org.junit.Test;
import static org.junit.Assert.*;

/**Test class for the Number class
  * 
  * @author Deethya Makonahalli
  */
public class NumberTest {

    //Test for the constructor of Number Class
    @Test
    public void testConstructor() {
        double constructor = 5.0;
        Number number = new Number(constructor);
        assertEquals(constructor, number.value(), 0.001);
    }

    
    //Test for whether the String form of the number is returned
    @Test
    public void testToString() {
        double value = 5.0;
        Number number = new Number(value);
        assertEquals("5.0", number.toString(value));
     }
    
    
    //Test for whether true is returned when the the numbers are equal
    @Test
    public void testEquals() {
        double value = 5.0;
        Number number = new Number(value);

        // Test when the number to compare is equal to the value of the Number object
        assertTrue(number.equals(value));

        // Test when the number to compare is different from the value of the Number object
        assertFalse(number.equals(10.0));
     }
    
    
    //Test for whether the value is still returned with no input
    @Test
     public void testValueWithZeroInput() {
        double valueinput = 0.0;
        Number valnumber = new Number(valueinput);
        assertEquals(valueinput, valnumber.value(), 0.001);
     }
    
    
    //Test for whether the value is returned with a mid range input
     @Test
     public void testValueWithMiddleInput() {
        double valueinputmid = 5.0;
        Number valnumbermid = new Number(valueinputmid);
        assertEquals(valueinputmid, valnumbermid.value(), 0.001);
     }
     
    
     //Test for whether the value is returned with a large input
     @Test
     public void testValueWithManyInput() {
        double valueinputmany = 50.0;
        Number valnumbermany = new Number(valueinputmany);
        assertEquals(valueinputmany, valnumbermany.value(), 0.001);
     }

     
     //Test for whether the derivative of the Number is returned 
     @Test
     public void testDerivative() {
      
        //Create Instance of Number 
        Number numberforderivative = new Number(5.0);
        
        //Call method
        Function derivative = numberforderivative.derivative();
        
        //Asserts the return will be of type number and equal 0
        assertTrue(derivative instanceof Number);
        assertEquals(0.0, ((Number) derivative).value(), 0.001);
    }
}