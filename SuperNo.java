
// super number is a number whose even digit sum must be equals to the odd digit sum of that number
class SuperNo {
	public static void main(String args[])
	{
		int n=1253,r;
		int sum1=0,sum2=0;

		while(n>0)
		{
			r=n%10;
			if(r%2==0)
			{
				sum1=sum1+r;
			}
			else{
				sum2=sum2+r;
			}
			n=n/10;
		}

		if(sum1==sum2)
		{
			System.out.println("This number is a super number.");
		}
		else
		{
			System.out.println("This number is not a super number.");
		}
	}
}