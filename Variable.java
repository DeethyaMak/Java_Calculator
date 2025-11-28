/**
 * The class Variable represents the function variable 'x'
 * 
 * @author Deethya Makonahalli
 * 
 */
public class Variable extends Function{
  
  
  /**
   * Variable Class constructor
   */
  public Variable(){ 
  }
  
  
  /**
   * Return the variable x
   * @param null
   * @return String form of x
   */
  public String toString(){
    return "x";
  }
  
  
  /**
   * Returns whether an Object is of type Variable
   * @param the input Object function
   * @return true if the input is of type Variable
  */
   public boolean equals(Object obj) {
    return obj instanceof Variable;
   }
  
  
  /**
   * Return the input value substituted into the function
   * @param double input value
   * @return the same double input
   */  
   public double value(double input){
    return input;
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
   * Return the derivative of x
   * @param null
   * @return Number 1 which is the derivative of x
   */
   public Function derivative(){
   return new Number(1);
   }
  
}
  
