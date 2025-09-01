import java.util.Scanner;
class AverageOfNumbers{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.println("Enter numbers:");
double num1= sc.nextDouble();
double num2= sc.nextDouble();
double num3= sc.nextDouble();
double num4= sc.nextDouble();
double num5= sc.nextDouble();
System.out.println("Average:"+ (num1+num2+num3+num4+num5)/5);
sc.close();
}
}


