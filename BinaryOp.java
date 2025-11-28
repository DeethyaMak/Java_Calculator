/**
 * The BinaryOp class that represnts operators and operands
 * 
 * @author Deethya Makonahalli
 * 
 */

import java.util.Objects;

public class BinaryOp extends Function{
  
  /**
   * The field for the math operators of type Op
   */
   private Op operator;
   /**
    * The field for the double left operand of a function
    */
   private Function leftOperand;
   /**
    * The field for a double right operand of a function
    */
   private Function rightOperand;
   /**
    * The field for Numbers in operations of type double
    */
   private double leftVal;
   /**
    * The field for Numbers in operations of type double
    */ 
   private double rightVal;
  
   
   /**
    * An enumeration representing different math operators
    */
    public enum Op{
    /**
     * Represents a plus operator
     */
    PLUS("+"),
    /**
     * Represents a minus operator
     */
    SUB("-"),
    /**
     * Represents the multiplication operator
     */
    MULT("*"),
    /**
     * Represents the division operator
     */
    DIV("/");
    
    
   /**
    * The field for operators within the nested class
    */
    private final String symbol;
    
    
   /**
    * Constructor for Op Class
    */
    Op(String symbol) {
     this.symbol = symbol;
     }
   } 
  
 
  /**
   * Constructor for BinaryOp Class
   */
   public BinaryOp(Op operator, Function leftOperand, Function rightOperand){
     this.operator = operator;
     this.leftOperand = leftOperand;
     this.rightOperand = rightOperand;
   }
 
   
  /**
   * Return the operator
   * @param null
   * @return the operator of type Op
   */
   public Op getOperator(){
    return operator;  
   }
   
   
  /**
   * Returns the left operand 
   * @param null
   * @return the double left operand of the function
   */
   public Function getLeftOperand(){
     return leftOperand;
   }
   
   
  /**
   * Returns the right operand 
   * @param null
   * @return the double right operand of the function
   */
   public Function getRightOperand(){
     return rightOperand;
  }
 
   
  /**
   * Returns the String form of the left and right operands linked but a math operator
   * @param null
   * @return String form of an equation
   */
   public String toString() {
    String leftStr = leftOperand.toString();
    String rightStr = rightOperand.toString();
    
    if (leftOperand instanceof BinaryOp && ((BinaryOp) leftOperand).operator != operator) {
        leftStr = "(" + leftStr + ")";
    }
    
    if (rightOperand instanceof BinaryOp && ((BinaryOp) rightOperand).operator != operator) {
        rightStr = "(" + rightStr + ")";
    }

    return leftStr + " " + operator.symbol + " " + rightStr;
   }
  
  /**
   * Returns a zero value and defines the Enum operations
   * @param a double input value
   * @return 0 as value is incompatible with type
   */
   public double value(double input){
  
     switch(operator){
       case PLUS:
         return leftVal + rightVal;
       case SUB:
         return leftVal - rightVal;
       case MULT:
         return leftVal*rightVal;
       case DIV:
         return leftVal/rightVal;
       
     }
     return input;
   }
  
   
   /**
    *Returns true if the two BinaryOp instances are equal
    * @param an instance of type BinaryOp or object
    * @returns true if the two have the same operator and operands
    */
    public boolean equals(Object obj) {
    if (this == obj) {
        return true;
    }
    if (obj == null || getClass() != obj.getClass()) {
        return false;
    }
    BinaryOp other = (BinaryOp) obj;
    return operator == other.operator && 
           Objects.equals(leftOperand, other.leftOperand) && 
           Objects.equals(rightOperand, other.rightOperand);
    }
   
   
  /**
   * Returns the derivative
   * @param null
   * @returns an exception error
   */
   public Function derivative(){
     throw new UnsupportedOperationException("Derivative is not possible") ;
   }
    
}
  


