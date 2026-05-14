import java.util.*;

abstract class parent{
	Scanner sc= new Scanner(System.in);
int n;
	public void set(){
		System.out.println("Enter a number: ");
		 n=sc.nextInt();
		int fact=1;
	for(int i=1;i<=n;i++){
		fact*=i;
}
System.out.println("Factorial is: "+fact);
			}

abstract void show();
}

class info extends parent{
	public void show(){
		for(int i=0;i<n;i++){
			for(int j=0;j<=i;j++){
				System.out.print("* ");
}
System.out.println();
}
}

}

public class Practice8{
	public static void main(String[] args){
		parent obj=new info();
		obj.set();
obj.show();
}
}