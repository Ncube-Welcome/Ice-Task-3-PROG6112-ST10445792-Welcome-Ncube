/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package employeedataentry;

import java.util.Scanner;

public class EmployeeDataEntry
{
    public static void main(String[] args) 
    {
        Scanner input = new Scanner(System.in);
        
        System.out.println("=== Employee Data Entry System ===");
        
        int empNumber = 0;
        double payRate = 0.0;
        boolean validInput = false;
        
        try
        {
            while (!validInput)
            {
                try
                {
                    System.out.print("Enter employee number (1000-9999): ");
                    String empNumStr = input.nextLine();
                    
                    if (!isNumeric(empNumStr))
                    {
                        throw new EmployeeException(0);
                    }
                    
                    empNumber = Integer.parseInt(empNumStr);
                    if (empNumber < 1000)
                    {
                        throw new EmployeeException(1);
                    }
                    if (empNumber > 9999)
                    {
                        throw new EmployeeException(2);
                    }
                    
                    validInput = true;
                }
                catch(EmployeeException e)
                {
                    System.out.println("Error: " + e.getMessage());
                    System.out.println("Please try again.\n");
                }
            }
            
            validInput = false;
            
            
            
            while (!validInput)
            {
                try
                {
                    System.out.print("Enter hourly pay rate (R9.00-R25.00): ");
                    String payRateStr = input.nextLine();
                    
                    if (payRateStr.startsWith("R"))
                    {
                        payRateStr = payRateStr.substring(1);
                    }
                    
                    if (!isNumeric(payRateStr))
                    {
                        throw new EmployeeException(3);
                    }
                    
                    payRate = Double.parseDouble(payRateStr);
                    if (payRate < 9.00)
                    {
                        throw new EmployeeException(4);
                    }
                    if (payRate > 25.00)
                    {
                        throw new EmployeeException(5);
                    }
                    
                    validInput = true;
                }
                catch(EmployeeException e)
                {
                    System.out.println("Error: " + e.getMessage());
                    System.out.println("Please try again.\n");
                }
            }
            
            
            System.out.println("\nValid Employee data");
            System.out.println("Employee Number: " + empNumber);
            System.out.println("Hourly Pay Rate: R" + String.format("%.2f", payRate));
        }
        catch(NumberFormatException e)
        {
            System.out.println("Number format error: " + e.getMessage());
        }
        catch(Exception e)
        {
            System.out.println("Unexpected error: " + e.getMessage());
        }
        finally
        {
            input.close();
        }
    }
    
    
    
    private static boolean isNumeric(String str) 
    {
        if (str == null || str.trim().isEmpty()) 
        {
            return false;
        }
        try 
        {
            Double.parseDouble(str);
            return true;
        } 
        catch (NumberFormatException e) 
        {
            return false;
        }
    }
}