
//AutoBiographical number is that number whose digit count and digit sum must be equal then only it will be called as a autobiographical number.
class AutoBiographicalNo{
	public static void main(String args[])
	{
		int n=1210;
		int r,count=0,sum=0;
		int temp=n;

		while(temp>0)
		{
			temp=temp/10;
			count++;
		}

		temp=n;

		while(temp>0)
		{
			r=temp%10;
			sum=sum+r;
			temp=temp/10;
		}

		if(sum==count)
		{
			System.out.println("This number is AutoBiographicalNo.");
		}
		else{
			System.out.println("This number is not AutoBiographicalNo.");
		}

	}
}