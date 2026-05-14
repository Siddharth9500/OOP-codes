import java.util.*;

public class Practice3{
	Practice3(){
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the size of array: ");
	int size=sc.nextInt();
int arr[]=new int[size];
	System.out.println("Enter the array elements:");
int sum=0;
	for(int i=0;i<size;i++){
		arr[i]=sc.nextInt();
		sum+=arr[i];	
}
	System.out.println("Your array elements are: ");
	System.out.print("[");
	for(int i=0;i<size;i++){
	System.out.print(arr[i]+" ");
	}
	System.out.println("]");

	System.out.println("Sum of array elements is: " +sum);
	int avg=sum/size;
	System.out.println("Average of array elements is: "+avg);
	
	int min=arr[0];
	for(int i=1;i<size;i++){
	if(arr[i]<min){
		min=arr[i];
}
}
	System.out.println("Minimum array element is: "+min);
	

int max=arr[0];
	for(int i=1;i<size;i++){
	if(arr[i]>max){
		max=arr[i];
}
}
	System.out.println("Maximum array element is: "+max);

System.out.println("Enter the element to find: ");
int ele=sc.nextInt();
int search_ele=0;
for(int i=0;i<size;i++){
	if(arr[i]==ele){
		System.out.println("Element found at position: "+i);
search_ele=1;
}
}
if(search_ele==0){
	System.out.println("Element not found!");
}
}
public static void main(String[] args){
	Practice3 obj=new Practice3();
}
}