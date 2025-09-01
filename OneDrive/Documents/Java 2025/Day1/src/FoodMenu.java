import java.util.Scanner;
class FoodMenu{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
double Dosa = 50.00;
double Samosa =15.00;
double Idli =40.00;
boolean exit=false;
double bill=0.00;
int Qty;
while(!exit){
System.out.println("----Food-Menu--");
System.out.println("Enter the food you want");
System.out.println("1-Dosa");
System.out.println("2-Samosa");
System.out.println("3-Idli");
System.out.println("Enter 0 to exit the app");
System.out.println("Enter the choice along with quantity");
int choice=sc.nextInt();
switch(choice){
case 1:
 Qty=sc.nextInt();

bill=bill+(Qty*Dosa);
System.out.println("Dosa total bill: " + bill);
break;
case 2: 
 Qty=sc.nextInt();


bill=bill+(Qty*Samosa);
System.out.println("Samosa total bill :"+ bill);
break;
case 3:
 Qty=sc.nextInt();
 
bill=bill+(Qty*Idli);
System.out.println("Idli total bill :"+ bill);
break;
case 0: System.out.println("Generating bill");
System.out.println("total bill:"+bill);
exit=true;
break;
}
}
sc.close();
}
}




