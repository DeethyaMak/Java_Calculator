/**
* A Class that represents a logrithmic function
* 
* @author Deethya Makonahalli
* 
*/

import java.util.Objects;

public class Log extends BinaryOp implements Operators{
 
 /**
   * This is a field of type Function that represents the log function operand
   */
 private Function operand;
 /**
   * This is a field of type Op for the operators in a log function
   */
 private Op operator;
 /**
   * This is a field of type Function that represents the left operand of a log function
   */
 private Function leftOperand;
 /**
   * This is a field of type Function that represents the right operand of a log function
   */
 private Function rightOperand;
  
   /**
   * Log Class constructor
   */
  public Log(Op operator, Function leftOperand, Function rightOperand, Function operand){
    super(operator, leftOperand, rightOperand);
    this.operand = operand;
    }
  
  
  /**
   * Returns the a log funtion
   * @param null
   * @returns a String which represents the log function
   */
   public String toString(){
    return "Log["+ operand.toString() +"]";
   }
  
 
  /**
   * Returns the operand of a log function
   * @param null
   * @returns an operand of a function of type Function
   */
   public Function getOperand(){
    return operand;
   }
  
  
  /**
   * Returns whether an input is the same log function
   * @param the operand of the function of type of Function
   * @returns true if the operand is the same as that in the log function
   */
   public boolean equals(Object operand2) {
        if (this == operand2) {
            return true;
        }
        if (operand2 == null || getClass() != operand2.getClass()) {
            return false;
        }
        Log other = (Log) operand2;
        return Objects.equals(operand, other.operand);
     }
  
  
  /**
   * Returns the value of the input substituted into the function
   * @param the double input value
   * @returns a double which shows the output of th log function for that input
   */
   public double value(double input){
    return Math.log(operand.value(input));  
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
   * Returns the derivative of a log function
   * @param null
   * @returns a Function which represents the derivative of a log function
   */ 
   public Function derivative(){
    Function coefficient = operand.derivative();
    return new BinaryOp(Op.DIV, new Number(1), coefficient);//log derived is 1/x
   }
  
}
