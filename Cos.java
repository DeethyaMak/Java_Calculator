/**
 * The class Cos represents the function variable 'x'
 * 
 * @author Deethya Makonahalli
 * 
 */

import java.util.Objects;

public class Cos extends BinaryOp implements Operators{
  
  /**
   * This is a field of type Function that represents the cosine function operand
   */
  private Function operand;
  /**
   * This is a field of type Op that represents the Cosine function operator
   */
  private Op operator;
  /**
   * This is a field of type Function that represents the left operand of a cosine function
   */
  private Function leftOperand;
  /**
   * This is a field of type Function that represents the right operand of a cosine function 
   */
  private Function rightOperand;
  /**
   * This is a field of type double that represents the input of a function
   */
  private double input;
  
  /**
   * Cos Class constructor
   */
  public Cos(Op operator, Function leftOperand, Function rightOperand, Function operand){
    super(operator, leftOperand, rightOperand);
    this.operand = operand;
  }
  
  
  /**
   * Returns the Cos Function operand
   * @param null
   * @returns a operand of type Function
   */
   public Function getOperand(){
    return operand;
  }
  
   
  /**
   * Returns whether the two cosine functions are the same
   * @param an operand of type Object
   * @returns true if the operands are the same
   */
   public boolean equals(Object operand2) {
        if (this == operand2) {
            return true;
        }
        if (operand2 == null || getClass() != operand2.getClass()) {
            return false;
        }
        Cos other = (Cos) operand2;
        return Objects.equals(operand, other.operand);
    }
  
   
  /**
   * Returns the value of a cosine function at a particular input
   * @param the double input value
   * @returns a double which shows the output of the cosine function for that input
   */
   public double value(double input){
    return Math.cos(operand.value(input));
  }
   
  
  /**
   * Returns an UnsupportedOperationException as the function is in terms of x
   * @param null
   * @return a String showing that an input is required for the Function type
   */  
   public double value(){
    throw new UnsupportedOperationException("Input is required for this function");
    }
   
  
  /**
   * Returns the derivative of the Cosine Function
   * @param null
   * @returns a derivative of type Function
   */
   public Function derivative(){
    return new BinaryOp(BinaryOp.Op.MULT, new Number(-1), new Sin(operator, leftOperand, rightOperand, operand ));//negative sin represented by mutiplying by -1
  }
  
   
}
  
