class CharVeriSys{
	public static void main(String args[])
	{
		char abc='0';
			if(abc>=0 && abc<=9)
			{
				System.out.println("The entered character is a digit");
			}

	
				if(abc=='A'||abc=='I'||abc=='E'||abc=='O'||abc=='U')
				{
					System.out.println("The entered character is Uppercase vowels.");
				}
				else{
					System.out.println("The entered character is upercase consonents.");
				}


				if(abc=='a'||abc=='i'||abc=='e'||abc=='o'||abc=='u')
				{
					System.out.println("The entered character is lowercase vowels.");
				}
				else{
					System.out.println("The entered character is lowercase consonents.");
				}


			if(abc=='@'||abc=='$'||abc=='('||abc==')'||abc=='+')
			{
				System.out.println("The entered character is special symbols.");
			}
	}
}
