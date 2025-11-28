/**
 * The Number class represents a number
 * 
 * @author Deethya Makonahalli
 * 
 */
public class Number extends Function{
  
   /**
   * The field for the user input of a double value that will represent the "number"
   */
  private double val;
   /**
   * The field for the user input of a double value in value method
   */
  private double input;
   /**
   * The field for the user input of a double value in equals method
   */
  private double numbertocompare;
   
  
  /**
   * Number Class constructor
   */
   public Number(double val){
    this.val = val;
   }
  
   
  /**
   * Returns the String representation of a Number
   * @param the double value to be inputed 
   * @return the String form of the value
   */
   public String toString(double val){
    return Double.toString(val);
   }
  
   
  /**
   * Return whether the two numbers are the same
   * @param the double number
   * @return true if the input is the same number
   */
   public boolean equals(double numbertocompare){
    if(numbertocompare == val){
      return true;
    }else{
      return false;
     }
    }
  
   
  /**
   * Return the value of the Number
   * @param double input value
   * @return the same double input
   */
   public double value(double input){
     return input;
   }
   
  
  /**
   * Returns the number value
   * @param null
   * @return a double representing the number
   */  
   public double value(){
    return val;
    }
   
  
  /**
   * Return the derivative of a number
   * @param null
   * @return 0 for derivative of constant
   */
   public Function derivative(){
    return new Number(0);
   }
 
    
 }


  
