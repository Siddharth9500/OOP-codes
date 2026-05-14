import java.util.*;

interface input{
	void in();
}

interface operations extends input{
	void ct();
}

interface calculate implements operations{
	int n1;
Scanner sc=new Scanner(System.in);
	void in(){
	System.out.println("Enter a number: ");
	n1=sc.nextInt();
	System.out.println("You entered a number: "+n1);
}

	void ct(){
	for(int i=0;i<n1;i++){
		for(int j=0;j<n1;j++){
			if(i==0 || i==n1-1 || j==0 || j==n1-1){
				System.out.print("* ");
}
			else{
				System.out.print("  ");
}
}
System.out.println();
}
}

public class Practice6{
public static void main(String[] args){
	calculate obj = new calculate();
	obj.in();
	obj.ct();
}
}