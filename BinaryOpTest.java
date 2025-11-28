import org.junit.Test;
import static org.junit.Assert.*;

/**Test class for the BinaryOp class
  * 
  * @author Deethya Makonahalli
  */
public class BinaryOpTest {

    //Test of the constructors and Getters of the BinaryOp class
    @Test
    public void testConstructorAndGetters() {
        Function leftOperand = new Variable();
        Function rightOperand = new Number(5.0);
        BinaryOp.Op operator = BinaryOp.Op.PLUS;

        BinaryOp binaryOp = new BinaryOp(operator, leftOperand, rightOperand);
        
        //Getting the inputted operator
        assertEquals(operator, binaryOp.getOperator());
        
        //Getting the inputted left operand
        assertEquals(leftOperand, binaryOp.getLeftOperand());
        
        //Getting the inputted right operand
        assertEquals(rightOperand, binaryOp.getRightOperand());
    }

    
    //Test for whether the string form of the Binary operator is returned by the method
    @Test
    public void testToString() {
        // Test addition
        Function leftAdd = new Number(2);
        Function rightAdd = new Number(3);
        BinaryOp addOp = new BinaryOp(BinaryOp.Op.PLUS, leftAdd, rightAdd);
        assertEquals("2.0 + 3.0", addOp.toString());

        // Test subtraction
        Function leftSub = new Number(5);
        Function rightSub = new Number(3);
        BinaryOp subOp = new BinaryOp(BinaryOp.Op.SUB, leftSub, rightSub);
        assertEquals("5.0 - 3.0", subOp.toString());

        // Test multiplication with nested BinaryOp
        Function leftMul = new BinaryOp(BinaryOp.Op.PLUS, new Number(2), new Number(3));
        Function rightMul = new Number(4);
        BinaryOp mulOp = new BinaryOp(BinaryOp.Op.MULT, leftMul, rightMul);
        assertEquals("(2.0 + 3.0) * 4.0", mulOp.toString());

        // Test division with nested BinaryOp
        Function leftDiv = new Number(10);
        Function rightDiv = new BinaryOp(BinaryOp.Op.SUB, new Number(6), new Number(2));
        BinaryOp divOp = new BinaryOp(BinaryOp.Op.DIV, leftDiv, rightDiv);
        assertEquals("10.0 / (6.0 - 2.0)", divOp.toString());
    }
    
    
    //Test for the value evaluation method in Binary Op
    @Test
    public void testValue() {
        Function leftOperand = new Number(10.0);
        Function rightOperand = new Number(5.0);

        //Tests whether the method adds two numbers when the plus operator is called
        BinaryOp.Op operator = BinaryOp.Op.PLUS;
        BinaryOp binaryOp = new BinaryOp(operator, leftOperand, rightOperand);
        assertEquals(15.0, binaryOp.value(0), 0.001);

        //Tests whether the method subtracts two numbers when the minus operator is called
        operator = BinaryOp.Op.SUB;
        binaryOp = new BinaryOp(operator, leftOperand, rightOperand);
        assertEquals(5.0, binaryOp.value(0), 0.001);

        //Tests whether the method multiplies two numbers when the multiply operator is called
        operator = BinaryOp.Op.MULT;
        binaryOp = new BinaryOp(operator, leftOperand, rightOperand);
        assertEquals(50.0, binaryOp.value(0), 0.001);

        //Tests whether the method divides two numbers when the division operator is called
        operator = BinaryOp.Op.DIV;
        binaryOp = new BinaryOp(operator, leftOperand, rightOperand);
        assertEquals(2.0, binaryOp.value(0), 0.001);
    }

    
    //Test when two equal BinaryOp instances are compared
    @Test
    public void testEquals() {
        Function leftOperand1 = new Number(2);
        Function rightOperand1 = new Number(3);
        BinaryOp op1 = new BinaryOp(BinaryOp.Op.PLUS, leftOperand1, rightOperand1);

        Function leftOperand2 = new Number(2);
        Function rightOperand2 = new Number(3);
        BinaryOp op2 = new BinaryOp(BinaryOp.Op.PLUS, leftOperand2, rightOperand2);

        assertEquals(op1, op2);
    }

    
    //Test when two different BinaryOp instances are compared
    @Test
    public void testNotEquals() {
        Function leftOperand1 = new Number(2);
        Function rightOperand1 = new Number(3);
        BinaryOp op1 = new BinaryOp(BinaryOp.Op.PLUS, leftOperand1, rightOperand1);

        Function leftOperand2 = new Number(4);
        Function rightOperand2 = new Number(5);
        BinaryOp op2 = new BinaryOp(BinaryOp.Op.PLUS, leftOperand2, rightOperand2);

        assertNotEquals(op1, op2);
    }
    
    
    //Test for the derivative method which returns an exception
    @Test(expected = UnsupportedOperationException.class)
    public void testDerivative() {
        // Create left and right operands
        Function leftOperand = new Number(5.0);
        Function rightOperand = new Variable();

        // Create BinaryOp object with a specific operator
        BinaryOp binaryOp = new BinaryOp(BinaryOp.Op.PLUS, leftOperand, rightOperand);

        // Attempt to call derivative() method, which should throw UnsupportedOperationException
        binaryOp.derivative();
    }
}