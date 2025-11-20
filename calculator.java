import java.util.Scanner;

/**
 * Write a description of class calculator here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class calculator
{
    public static void main(String[]arg)
    { Scanner sc=new Scanner (System.in);
      System.out.println("Enter First number:");
      float waterlevel=sc.nextFloat();
      
      String Warning=(waterlevel>1000)?"Warning":"Normal";
      System.out.println("The water level is at,"+Warning);
        
    }
}