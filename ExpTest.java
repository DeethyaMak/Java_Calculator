import org.junit.Test;
import static org.junit.Assert.*;

/**Test class for the Exp class
  * 
  * @author Deethya Makonahalli
  */
public class ExpTest {

    //Test for the constructor of Exp Class
    @Test
    public void testConstructorAndGetters() {
        Function leftOperand = new Variable();
        Function rightOperand = new Number(5.0);
        Function operand = new Variable();
        BinaryOp.Op operator = BinaryOp.Op.PLUS;

        Exp exp = new Exp(operator, leftOperand, rightOperand, operand);

        //Getting the inputted operator
        assertEquals(operator, exp.getOperator());
        
        //Getting the inputted operand
        assertEquals(operand, exp.getOperand());
    }
    
    
    //Test for whether the String Form of the Exponential Function is Returned
    @Test
    public void testToString() {
        Function operand = new Variable();
        Exp exp = new Exp(BinaryOp.Op.PLUS, null, null, operand);

        assertEquals("Exp[x]", exp.toString());
    }
    
    
    //Test for whether the method accurately tests when two exponential functions are the same
    @Test
    public void testEquals() {
        //Function operand
        Function operand1 = new Variable();
        Exp exp1 = new Exp(BinaryOp.Op.PLUS, null, null, operand1);

        //Second function operand
        Function operand2 = new Variable();
        Exp exp2 = new Exp(BinaryOp.Op.PLUS, null, null, operand2);

        assertEquals(exp1, exp2);
    }
    

    //Test for whether the value of an exponential function is returned for zero
    @Test
    public void testValueForZeroInput() {
        Function operand = new Number(0.0);
        Exp exp = new Exp(BinaryOp.Op.PLUS, null, null, operand);
   
        //e^0 should return 1
        assertEquals(1.0, exp.value(0.0), 0.001);
    }
    

    //Test for whether the value of an exponential function is returned for middle
    @Test
    public void testValueForMiddleInputs() {
        Function operand = new Number(2.0);
        Exp exp = new Exp(BinaryOp.Op.PLUS, null, null, operand);

        //e^2 should return 7.389
        assertEquals(7.389, exp.value(2.0), 0.001);
    }

    
    //Test for whether the value of an exponential function is returned for many
    @Test
    public void testValueForManyInputs() {
        Function operand = new Number(5.0);
        Exp exp = new Exp(BinaryOp.Op.PLUS, null, null, operand);

        //e^5 should return 148.413
        assertEquals(148.413, exp.value(5.0), 0.001);
    }

    
    //Test for the exception handling with no input
    @Test(expected = UnsupportedOperationException.class)
    public void testValueWithoutInput() {
        Function operand = new Number(10.0);
        Exp exp = new Exp(BinaryOp.Op.PLUS, null, null, operand);

        exp.value(); // This should throw UnsupportedOperationException
    }

    
    //Test for whether the Derivative of the Exponetial function is returned 
    @Test
    public void testDerivative() {
        // Create a variable operand
        Function operand = new Variable();

        // Create an Exp object with the variable operand
        Exp exp = new Exp(BinaryOp.Op.PLUS, null, null, operand);

        // Calculate the derivative of the Exp object
        Function derivative = exp.derivative();

        // Check if the derivative is a BinaryOp object
        assertTrue(derivative instanceof BinaryOp);

        // Cast the derivative back to BinaryOp
        BinaryOp binaryOp = (BinaryOp) derivative;

        // Check if the operator of the BinaryOp is MULT
        assertEquals(BinaryOp.Op.MULT, binaryOp.getOperator());

        // Check if the left operand of the BinaryOp is the derivative of the original operand
        assertTrue(binaryOp.getLeftOperand() instanceof Function);

        // Check if the right operand of the BinaryOp is the original operand
        assertTrue(binaryOp.getRightOperand() instanceof Variable);
    }
}