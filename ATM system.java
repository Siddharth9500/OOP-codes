import java.util.*;

public class Practice5{
	void Operations(){
	int ch,balance=50000,withdraw,deposit,check_balance;
Scanner sc=new Scanner(System.in);
try{
do{
	System.out.println("Welcome to ATM System!");
	System.out.println("Select the option below: ");
	System.out.println("1. Withdraw Amount");
	System.out.println("2. Deposit Amount");
	System.out.println("3. Check Balance");
	System.out.println("4. Exit");
	ch = sc.nextInt();
	
	switch(ch){
	case 1:{
	System.out.println("Enter the amount to withdraw: ");
	withdraw=sc.nextInt();
	if(withdraw>balance){
		System.out.println("Insufficient funds.");
}
	else{
		balance-=withdraw;
}
	System.out.println("Amount of Rs."+withdraw +" successfully withdrawed.");
	System.out.println("Amount left after withdrawal: "+balance);
break;
}

	case 2:{
		System.out.println("Enter the amount to deposit: ");
		deposit=sc.nextInt();
		balance+=deposit;
	System.out.println("Amount of Rs."+deposit+" deposited successfully.");
	System.out.println("Amount after deposit is: "+balance);
break;
}

	case 3:{
		System.out.println("Your present balance is: "+balance);
break;
}

	case 4:{
break;
}

default:{
	System.out.println("Enter a valid choice.");
}



}

}while(ch!=4);}
catch(Exception e){
	System.out.println(e.getMessage());
}

}

public static void main(String[] args){
	Practice5 obj=new Practice5();
	obj.Operations();
}
}