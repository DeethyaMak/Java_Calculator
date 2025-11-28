import org.junit.Test;
import static org.junit.Assert.*;

/**Test class for the Sin class
  * 
  * @author Deethya Makonahalli
  */
public class SinTest {
    
  
   //Test for the constructor of Sin Class
    @Test
    public void testConstructorAndGetters() {
        Function leftOperand = new Variable(); 
        Function rightOperand = new Number(5.0);
        Function operand = new Variable();
        BinaryOp.Op operator = BinaryOp.Op.PLUS;

        Sin sin = new Sin(operator, leftOperand, rightOperand, operand);

        //Getting operator
        assertEquals(operator, sin.getOperator());
        
        //Getting operand
        assertEquals(operand, sin.getOperand());
    }

    
    //Test whether the equals method returns true when two sin operands are the same
    @Test
    public void testEquals() {
        //First Function
        Function operand1 = new Variable();
        Sin sin1 = new Sin(BinaryOp.Op.PLUS, null, null, operand1);

        //Second Function
        Function operand2 = new Variable();
        Sin sin2 = new Sin(BinaryOp.Op.PLUS, null, null, operand2);

        assertEquals(sin1, sin2);
    }

    
    //Test whether the inputed value of sin is returned 
    @Test
    public void testValueForZeroInput() {
        Function operand = new Number(0.0);
        Sin sin = new Sin(BinaryOp.Op.PLUS, null, null, operand);

        //sin(0) = 0
        assertEquals(0.0, sin.value(0.0), 0.001);
    }

   
   //Test whether the inputed value of sin is returned for middle
    @Test
    public void testValueForMiddleInput() {
        Function operand = new Number(Math.PI / 2);
        Sin sin = new Sin(BinaryOp.Op.PLUS, null, null, operand);

         //sin(π/2) = 1
        assertEquals(1.0, sin.value(Math.PI / 2), 0.001);
    }

    
    //Test whether the inputed value of sin is returned for many
    @Test
    public void testValueForManyInputs() {
        Function operand = new Number(3 * Math.PI); 
        Sin sin = new Sin(BinaryOp.Op.PLUS, null, null, operand);

        //sin(3π) = 0
        assertEquals(0.0, sin.value(3 * Math.PI), 0.001);
    }
    
    
    //Test for exception with no input
    @Test(expected = UnsupportedOperationException.class)
    public void testValueWithoutInput() {
        Function operand = new Number(0.0);
        Sin sin = new Sin(BinaryOp.Op.PLUS, null, null, operand);

        sin.value(); // This should throw UnsupportedOperationException
    }

    
    //Test whether the derivative of sin is correctly returned 
    @Test
    public void testDerivative() {
        // Create a sin function with a variable operand
        Function operand = new Variable();
        Function sinFunction = new Sin(BinaryOp.Op.PLUS, null, null, operand);
        
        // Calculate the derivative of sin function
        Function derivative = sinFunction.derivative();
        
        // Expected derivative: cos(x)
        Function expectedDerivative = new Cos(BinaryOp.Op.PLUS, null, null, operand);
        
        // Check if the calculated derivative matches the expected derivative
        assertEquals(expectedDerivative, derivative);
    }
}