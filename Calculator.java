import java.util.Scanner;
class Calculator{
	public static void main(String args[])
	{
		boolean condition=true;
		do{
			Scanner obj=new Scanner(System.in);
			int ch;
			System.out.println("Select your choice: ");
			System.out.println("1.Addition");
			System.out.println("2.Subtraction");
			System.out.println("3.multiplication");
			System.out.println("4.Division");
			ch=obj.nextInt();




			switch(ch)
			{
			case 1:
				{
					System.out.println("Enter the First Number: ");
					int a=obj.nextInt();
					System.out.println("Enter the Second Number: ");
					int b=obj.nextInt();
					System.out.println("The addition of "+a+" and "+b+" is: "+Math.addExact(a,b));
					break;
				}

			case 2:
				{
					System.out.println("Enter the First Number: ");
					int a=obj.nextInt();
					System.out.println("Enter the Second Number: ");
					int b=obj.nextInt();
					System.out.println("The subtraction of "+a+" and "+b+" is: "+Math.subtractExact(a,b));
					break;
				}

			case 3:
				{
					System.out.println("Enter the First Number: ");
					int a=obj.nextInt();
					System.out.println("Enter the Second Number: ");
					int b=obj.nextInt();
					System.out.println("The multiplication of "+a+" and "+b+" is: "+Math.multiplyExact(a,b));
					break;
				}

			case 4:
				{
					System.out.println("Enter the First Number: ");
					int a=obj.nextInt();
					System.out.println("Enter the Second Number: ");
					int b=obj.nextInt();
					System.out.println("The division of "+a+" and "+b+" is: "+Math.floorDiv(a,b));
					System.out.println("The remainder of "+a+" and "+b+" is: "+Math.floorMod(a,b));
					break;
				}

			case 5:
				{
					condition=false;
					System.out.println("Thank you! Visit again");
					break;

				}

			default:
				{
					System.out.println("Invalid Choice!");
				}
			}
		}while(condition);
	}
}