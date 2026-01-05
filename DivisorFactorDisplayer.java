import java.util.Scanner;
class DivisorFactorDisplayer{
	public static void main(String args[])
	{
		Scanner obj=new Scanner(System.in);
		System.out.println("Enter the number: ");
		int n=obj.nextInt();

		System.out.print("This all are the divisor of that number: ");
		for(int i=1;i<=n;i++)
		{
			if(n%i==0)
			{
				System.out.print(i+" ");
			}
		}
	}
}