
//Beautiful no is a number whose even digit count must be equals to the odd digit count of that number
class BeautifulNo{
	public static void main(String args[])
	{
		int n=893272,r;
		int count1=0,count2=0;

		while(n>0)
		{
			r=n%10;         //finding the remainder which help in extracting the last digit of the number
			if(r%2==0)      //after getting the last digit we can check here that particular digit that it is even or odd
			{
				count1++;     //if it is even then count1 will increase
			}
			else{
				count2++;      // and if it is odd count2 will increase
			}
			n=n/10;            // after that we have to update our number n 
		}

		if(count1==count2)
		{
			System.out.println("This number is a beautiful no.");
		}
		else{
			System.out.println("This number is not a beautiful no.");
		}
	}
}

