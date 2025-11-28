import org.junit.Test;
import static org.junit.Assert.*;

/**Test class for the Cos class
  * 
  * @author Deethya Makonahalli
  */
public class CosTest {

  
    //Test for constructors and gettters of Cosine Class
    @Test
    public void testConstructorAndGetters() {
        Function leftOperand = new Variable();
        Function rightOperand = new Number(5.0);
        Function operand = new Variable();
        BinaryOp.Op operator = BinaryOp.Op.PLUS;

        Cos cos = new Cos(operator, leftOperand, rightOperand, operand);
  
        //Getting the inputted operator
        assertEquals(operator, cos.getOperator());
        
        //Getting the inputted operand
        assertEquals(operand, cos.getOperand());
    }
    
    
    //Test for whether the method returns true when the same cosine function is compared
    @Test
    public void testEquals() {
        //operand of function
        Function operand1 = new Variable();
        Cos cos1 = new Cos(BinaryOp.Op.PLUS, null, null, operand1);

        //operand of second function
        Function operand2 = new Variable();
        Cos cos2 = new Cos(BinaryOp.Op.PLUS, null, null, operand2);

        assertEquals(cos1, cos2);
    }

    
    //Test zero for the value evaluation
    @Test
    public void testValueForZeroInput() {
        Function operand = new Number(0.0);
        Cos cos = new Cos(BinaryOp.Op.PLUS, null, null, operand);

        //cos(0) = 1
        assertEquals(1.0, cos.value(0.0), 0.001);
    }

    
    //Test Middle for the value evaluation
    @Test
    public void testValueForMiddleInput() {
        Function operand = new Number(0); 
        Cos cos = new Cos(BinaryOp.Op.PLUS, null, null, operand);

        //cos(π/2) = 0
        assertEquals(0.0, cos.value(Math.PI / 2), 0.001);
    }

    
    //Test Many for the value evaluation
    @Test
    public void testValueForManyInputs() {
        Function operand = new Number(Math.PI); 
        Cos cos = new Cos(BinaryOp.Op.PLUS, null, null, operand);

        // cos(π) = -1
        assertEquals(-1.0, cos.value(Math.PI), 0.001);
    }
    
    
    //Test Exception Handling for the value evaluation
    @Test(expected = UnsupportedOperationException.class)
    public void testValueWithoutInput() {
        Function operand = new Number(0.0);
        Cos cos = new Cos(BinaryOp.Op.PLUS, null, null, operand);

        cos.value(); // This should throw UnsupportedOperationException
    }

    
    //Test for whether the derivative of a cosine function is returned
    @Test
    public void testDerivative() {
        // Create a cosine function with a variable operand
        Function operand = new Variable();
        Function cosFunction = new Cos(BinaryOp.Op.PLUS, null, null, operand);
        
        // Calculate the derivative of the cosine function
        Function derivative = cosFunction.derivative();
        
        // Expected derivative: -sin(x)
        Function expectedDerivative = new Sin(BinaryOp.Op.PLUS, null, null, operand);
        expectedDerivative = new BinaryOp(BinaryOp.Op.MULT, new Number(-1), expectedDerivative);
        
        // Check if the calculated derivative matches the expected derivative
        assertEquals(expectedDerivative, derivative);
    }
}