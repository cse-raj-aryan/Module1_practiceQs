class DigitCount{
	public static void main(String args[])
	{
		int n=2020762878;
		int count=0;
		while(n>0)
		{
			n=n/10;                //dividing the number by 10 until it less than 0 and by dividing evertime by 10 it remove the number and increase the count by 1
			count++;
		}
		System.out.println("The no of digits in a number is: "+count);
	}
}