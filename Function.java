/**
 * The Function abstract class defines the methods that will be in every
 * sub class such that each following class is of type Function
 * 
 * @author Deethya Makonhalli
 * 
 */

public abstract class Function{
  
  /**
   * The field for the user input of a double value 
   */
  private double input;
  
  
  /**
   * Class constructor
   */
  public Function(){     
  }
 
  
  /**
   * Return the output value of a function for an input
   * @param the double input value
   * return a double which is the mathematical value of the input
   * at the function
   */
  public abstract double value(double input);
  
  
  /**
   * Return the derivative of a function in type Function
   * @param no param
   * @return the derived function
   */
  public abstract Function derivative();
  
}