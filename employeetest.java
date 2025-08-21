/*Write a Java program using inheritance to create a class Employee with employee ID and 
name, and a subclass Salary to compute and display total salary using basic pay and HRA.*/

import java.util.* ;
class Employee
{
int eid;
String name;
}

class Salary extends Employee
{
double basicPay;
double hra;
double totalSalary; 
void disp()
{
Scanner scan=new Scanner(System.in);
System.out.println("---Employee Details Input---");
System.out.println("Enter Employee Id=");
eid=scan.nextInt();
System.out.println("Enter Employee Name=");
name=scan.next();
System.out.println("Enter Basic Pay=");
basicPay=scan.nextDouble();
System.out.println("Enter HRA=");
hra=scan.nextDouble();
}
void computedisp()
{
totalSalary = basicPay + hra;
//displayDetails();
System.out.println("---Employee Salary Details---");
System.out.println("Basic Pay: " + basicPay);
System.out.println("HRA: " + hra);
System.out.println("Total Salary: " + totalSalary);
}
}

public class employeetest 
{
public static void main(String args[]) 
{
       // Scanner scan=new Scanner("System.in");

        Salary employee = new Salary();
        employee.disp();
        employee.computedisp();
 }
}

