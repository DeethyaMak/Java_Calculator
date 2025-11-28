/**
 * The class Sin represents the function variable 'x'
 * 
 * @author Deethya Makonahalli
 * 
 */

import java.util.Objects;

public class Sin extends BinaryOp implements Operators{
  
  /**
   * This is a field of type Function that represents the sin function operand
   */
  private Function operand;
  /**
   * This is a field of type Op that represents the Cosine function operator
   */
  private Op operator; 
  /**
   * This is a field of type Function that represents the left operand of a sin function
   */
  private Function leftOperand; 
   /**
   * This is a field of type Function that represents the right operand of a sin function 
   */
  private Function rightOperand;
  
  
   /**
   * Sin Class constructor
   */
   public Sin(Op operator, Function leftOperand, Function rightOperand, Function operand){
    super(operator, leftOperand, rightOperand);
    this.operand = operand;
   }
  
  
  /**
   * Returns the Sin Function operand
   * @param null
   * @returns a operand of type Function
   */
   public Function getOperand(){
    return operand;
   }
  
  
  /**
   * Returns whether the two Sin functions are the same
   * @param the operand of type of Object of the function
   * @returns true if the two operands are the same
   */
   public boolean equals(Object operand2) {
        if (this == operand2) {
            return true;
        }
        if (operand2 == null || getClass() != operand2.getClass()) {
            return false;
        }
        Sin other = (Sin) operand2;
        return Objects.equals(operand, other.operand);
    }
  
  
  /**
   * Returns the value of the input substituted into the function
   * @param a double input value 
   * @returns a double result
   */
   public double value(double input){
    return Math.sin(operand.value(input));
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
   * Returns the Sin Function derivative
   * @param null
   * @returns the derivation of type Function
   */
   public Function derivative(){
    return new Cos(operator, leftOperand, rightOperand, operand);
  }
   
 }
  
  
