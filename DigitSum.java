class DigitSum{
	public static void main(String args[])
	{
		int n=2020;
		int r,sum=1;

		while(n>0)
		{
			r=n%10;            //storing the remainder(last digit of the number)
			sum=sum+r;         //adding the remainders
			n=n/10;             //updating the number so that updated number can be use
		}
		System.out.println("The sum of digit of the number is: "+sum);
	}
}