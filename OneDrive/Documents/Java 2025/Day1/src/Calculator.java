import java.util.Scanner;
class Calculator{
public static void main(String[] args){
	Scanner sc=new Scanner(System.in);
int choice;
System.out.println("Enter two numbers you want");
double num1=sc.nextDouble();
double num2=sc.nextDouble();

boolean exit = false;
while(!exit){

System.out.println("Enter the choice you want:");
choice =sc.nextInt();
switch(choice){
case 1: System.out.println("Sum of two numbers:"+ (num1 + num2));
break;
case 2: System.out.println("Substraction of two numbers is :" + (num1- num2));
break;
case 3: System.out.println("Multiplication of two numbers is :"+ (num1 * num2));
break;
case 4: System.out.println("Division of two numbers is:" +(num1/num2));
break;
default: System.out.println("Invalid option");
exit=true;
break;
} 
}
}
}