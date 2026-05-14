import java.util.*;
import java.lang.*;
class Practice2{
	void Power(int num,int p){
		double power=Math.pow(num,p);
		System.out.println("power is: " +power);
}
	
	void Power(float num,float p){
		double power=Math.pow(num,p);
System.out.println("Power is: "+power);
}

	void Power(){
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the number: ");
int num=sc.nextInt();
System.out.println("Enter the power to calculate: ");
int p=sc.nextInt();
double power=Math.pow(num,p);
System.out.println("Power is: "+power);
}

void Absolute(float n){
float absolute=Math.abs(n);
System.out.println("Absolute is: "+absolute);
	}

public static void main(String[] args)
{
	Practice2 obj= new Practice2();
obj.Power(2,3);
obj.Power(2.3f,1.2f);
obj.Power();
obj.Absolute(3.2f);

}
}