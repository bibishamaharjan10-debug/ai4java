package MyMathoperations;
import java.util.Scanner;


/**
 * Write a description of class grade here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class grade
{
   public static void main(String[]arg)
   {
     Scanner sc=new Scanner(System.in);
     System.out.println("Enter your grade");
     float grade=sc.nextFloat();
     
     String grades=(grade>=40)?"pass":"fail";
     System.out.println("your grade is "+grades);
    }
     
}