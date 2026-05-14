import java.util.*;
class Parent{
	String st;
	void straight(){
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter your string: ");
	st=sc.next();

}
}

class Child extends Parent{
	void reverse(){
	String palind="";
	for(int i=0;i<st.length();i++){
		palind=st.charAt(i)+palind;
}

	System.out.println("Original string is: "+st);
	System.out.println("Reversed string is: "+palind);
}
}

public class Practice4{
 public static void main(String[] args){
	Child obj=new Child();
	obj.straight();
	obj.reverse();
}
}