
//SPY no is that number whose digit sum must be equal to the digit product of the given number
class SpyNo{
	public static void main(String args[])
	{
		int n=123;
		int r,sum=0,pro=1;
		int temp=n;

		while(temp>0)
		{
			r=temp%10;
			sum=sum+r;
			temp=temp/10;
		}

		temp=n;
		while(temp>0)
		{
			r=temp%10;
			pro=pro*r;
			temp=temp/10;
		}

		if(sum==pro)
		{
			System.out.println("This number is SPY no.");
		}
		else{
			System.out.println("This number is not SPY no.");
		}
	}
}