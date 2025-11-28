/**
 * The class Exp represents the function variable 'x'
 * 
 * @author Deethya Makonahalli
 * 
 */

import java.util.Objects;

public class Exp extends BinaryOp implements Operators{
 
  /**
   * This is a field of type Function that represents the exponent function operand
   */
  private Function operand;
  /**
   * This is a field of type Op that represents the exponent function operator
   */
  private Op operator; 
  /**
   * This is a field of type double which represents the left operand of a exponent function
   */
  private Function leftOperand; 
  /**
   * This is a field of type double represnts the  right operand of a exponent function
   */
  private Function rightOperand;
  
  
  /**
   * Exp Class constructor
   */
   public Exp(Op operator, Function leftOperand, Function rightOperand, Function operand){
    super(operator, leftOperand, rightOperand);
    this.operand = operand;
   }
 
  
  /**
   * Returns the operand of a exponent function
   * @param null
   * @returns an operand of a function of type Function
   */
   public Function getOperand(){
   return operand; 
   } 
  
  
  /**
   * Returns the exponent funtion
   * @param null
   * @returns a String which represents the exponent function
   */
   public String toString(){
    return "Exp["+ operand.toString() +"]";
   }
 
  
  /**
   * Returns whether an input is the same exponent function
   * @param the operand of the function of type of Function
   * @returns true if the operand is the same as that in the exponent function
   */
   public boolean equals(Object operand2) {
        if (this == operand2) {
            return true;
        }
        if (operand2 == null || getClass() != operand2.getClass()) {
            return false;
        }
        Exp other = (Exp) operand2;
        return Objects.equals(operand, other.operand);
    }

 
  /**
   * Returns the value of a exponent function at a particular input
   * @param the double input value
   * @returns a double which shows the output of th exponent function for that input
   */
   public double value(double input){
    return Math.exp(operand.value(input));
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
   * Returns the derivative of a exponent function
   * @param null
   * @returns a Function which represents the derivative of a exponent function
   */ 
   public Function derivative(){
    Function coefficient = operand.derivative();
    return new BinaryOp(Op.MULT, coefficient, operand);//must be multiplied by operand derivative
  }
 
}
  
  
  
