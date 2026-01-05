class NumberVeriSys{
	public static void main(String args[])
	{
		int n=2;
		if(n<0 && n%2==0)
		{
			System.out.println(n+" is negative and even number");
		}
		if(n<0 && n%2!=0)
		{
			System.out.println(n+" is negative and odd number");
		}

		if(n>0 && n%2==0)
		{
			System.out.println(n+" is a positive and even number");
		}

		if(n>0 && n%2!=0)
		{
			System.out.println(n+" is positive and odd number");
		}

		if(n==0 && n%2==0 && n/2==0)
		{
			System.out.println(n+" is a neutral number");
		}
	}
}