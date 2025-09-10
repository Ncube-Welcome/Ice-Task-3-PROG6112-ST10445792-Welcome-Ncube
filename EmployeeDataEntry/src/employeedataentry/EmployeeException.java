/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package employeedataentry;

public class EmployeeException extends Exception {
    public EmployeeException(int messageIndex) {
        super(EmployeeMessages.MESSAGES[messageIndex]);
    }
}