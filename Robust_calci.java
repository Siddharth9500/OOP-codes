import java.util.*;
public class Practice{
Practice(){
	System.out.println("Robust Calculator");
	System.out.println("Enter your choice: ");

	System.out.println("1. Addition");
	System.out.println("2. Subtraction");
	System.out.println("3. Multipliation");
	System.out.println("4. Division");
	System.out.println("5. Modulus");
	Scanner sc=new Scanner(System.in);
	int choice=sc.nextInt();
	System.out.println("Enter 2 numbers: ");
	int n1=sc.nextInt();
	int n2=sc.nextInt();
	switch(choice){
		case 1:{
			System.out.println("Addition of 2 numbers is : " +(n1+n2));
break;
}
	case 2:{
			System.out.println("Subtraction of 2 numbers is : " +(n1-n2));
break;

}

case 3:{
			System.out.println("Multipication of 2 numbers is : " +(n1*n2));
break;

}

case 4:{
			System.out.println("Division of 2 numbers is : " +(n1/n2));
break;

}


case 5:{
			System.out.println("Modulus of 2 numbers is : " +(n1%n2));
break;

}

default:{
	System.out.println("Enter valid choice.");
}
}
}
public static void main(String[] args){
	Practice obj=new Practice();
}	


}