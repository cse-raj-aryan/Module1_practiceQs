class DigitProduct{
	public static void main(String args[])
	{
		int n=234;
		int r,product=1;
		while(n>0)
		{
			r=n%10;               //same as sum of digits
			product=product*r;
			n=n/10;
		}
		System.out.println("The product of all the digit in a number is: "+product);
	}
}