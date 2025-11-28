import org.junit.Test;
import static org.junit.Assert.*;

/**Test class for the Log class
  * 
  * @author Deethya Makonahalli
  */
public class LogTest {
    
    //Test for the constructor of Log Class
    @Test
    public void testConstructorAndGetters() {
        Function leftOperand = new Variable();
        Function rightOperand = new Number(5.0);
        Function operand = new Variable();
        BinaryOp.Op operator = BinaryOp.Op.PLUS;

        Log log = new Log(operator, leftOperand, rightOperand, operand);

        //Getting operator
        assertEquals(operator, log.getOperator());
       
        //Getting operand
        assertEquals(operand, log.getOperand());
    }

    
    //Test for whether a String form of the log function is returned
    @Test
    public void testToString() {
        Function operand = new Variable();
        Log log = new Log(BinaryOp.Op.PLUS, null, null, operand);

        assertEquals("Log[x]", log.toString());
    }

    
    //Test for whether when the same log function is compared it returns true
    @Test
    public void testEquals() {
        Function operand1 = new Variable();
        Log log1 = new Log(BinaryOp.Op.PLUS, null, null, operand1);

        Function operand2 = new Variable();
        Log log2 = new Log(BinaryOp.Op.PLUS, null, null, operand2);

        assertEquals(log1, log2);
    }
    
    
    //Test for whether the correct value of a log function is returned for zero
    @Test
    public void testValueForZeroInput() {
        Function operand = new Number(0.0);
        Log log = new Log(BinaryOp.Op.PLUS, null, null, operand);

        //log(0) should return negative infinity
        assertEquals(Double.NEGATIVE_INFINITY, log.value(0), 0.001);
    }

    
    //Test for whether the correct value of a log function is returned for Middle
    @Test
    public void testValueForMiddleInputs() {
        Function operand = new Number(5.0);
        Log log = new Log(BinaryOp.Op.PLUS, null, null, operand);

        //log(5) should return 1.609
        assertEquals(1.609, log.value(5), 0.001);
    }

    
    //Test for whether the correct value of a log function is returned for many 
    @Test
    public void testValueForManyInputs() {
        Function operand = new Number(10.0);
        Log log = new Log(BinaryOp.Op.PLUS, null, null, operand);

        //log(10) should return 2.303
        assertEquals(2.303, log.value(10), 0.001);
    }
    
    
    //Test for the exception handling 
    @Test(expected = UnsupportedOperationException.class)
    public void testValueWithoutInput() {
        Function operand = new Number(10.0);
        Log log = new Log(BinaryOp.Op.PLUS, null, null, operand);

        log.value(); // This should throw UnsupportedOperationException
    }

    
    //Test for whether the derivative of a log function is returned 
    @Test
    public void testDerivative() {
        // Create a variable operand
        Function operand = new Variable();

        // Create a Log object with the variable operand
        Log log = new Log(BinaryOp.Op.PLUS, null, null, operand);

        // Calculate the derivative of the Log object
        Function derivative = log.derivative();

        // Check if the derivative is a BinaryOp object
        assertTrue(derivative instanceof BinaryOp);

        // Cast the derivative back to BinaryOp
        BinaryOp binaryOp = (BinaryOp) derivative;

        // Check if the operator of the BinaryOp is DIV
        assertEquals(BinaryOp.Op.DIV, binaryOp.getOperator());

        // Check if the left operand of the BinaryOp is a Number with value 1
        assertTrue(binaryOp.getLeftOperand() instanceof Number);
        assertEquals(1.0, ((Number) binaryOp.getLeftOperand()).value(), 0.001);

        // Check if the right operand of the BinaryOp is the derivative of the original operand
        assertTrue(binaryOp.getRightOperand() instanceof Function);
    }
}