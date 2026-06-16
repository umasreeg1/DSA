import java.util.Scanner;
//Using Subtract Loop
public class EvenOrOdd{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);

		System.out.println("Enter a Number");
		int n=sc.nextInt();

		if(n<0)
			n=-n;
		for(;n>1;n-=2){

		}
		if(n==0)
			System.out.println("Even");
		else
			System.out.println("Odd");

		sc.close();
	}
}


