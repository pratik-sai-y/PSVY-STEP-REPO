import java.util.Scanner;
public class week1and2practice{
	public static void main(String[] args){
		/*level 1 ,question 1
		int cur_year = 2024;
		int birth_year = 2000;
		int Harry_Age = cur_year - birth_year;
		System.out.println("Harry's age is = "+ Harry_Age);

}
*/
		/* level 1 question 2
		int math_marks = 94;
		int phy_marks  = 95;
		int chem_marks = 96;
		double avg_marks = (math_marks + phy_marks + chem_marks) / 300.0;
		System.out.println("sams average marks are = "+avg_marks);*/
		
		/*level 1 question 3
		double kilometers = 10.8;
		double miles = kilometers / 1.61;
		System.out.println("the distance in miles is = " + miles);
		*/
		
		/*level 1 question 4
		double costprice = 129.0;
		double sellprice = 191.0;
		double profit = sellprice-costprice;
		double profitpercent = (profit/costprice) *100.0;
		System.out.println("the cost price is "+ costprice +" the sell price is " +sellprice);
		System.out.println("the profit is "+profit+" the profit percentage is " + profitpercent);
		*/

		/*level 2 question 1
		Scanner input = new Scanner(System.in);
		int number1,number2,output,operator;
		System.out.println("enter the first number");
		number1 = input.nextInt();
		System.out.println("enter the second number");
		number2 = input.nextInt();
		System.out.println("enter the operation (1 is +,2 is -,3 is *,4 is /)");
		input.nextLine();
		operator = input.nextInt();
		switch(operator){
			case 1:
				System.out.println("the addition of the numbers is" + (number1 + number2));
				break;
			case 2:
				System.out.println("the subtraction of the numbers is" + (number1 - number2));
				break;
			case 3:
				System.out.println("the multiplication of the numbers is" + (number1 * number2));
				break;
			case 4:
				System.out.println("the division of the numbers is" + (number1 * 1.0 / number2) );
				break;
		input.close();
		*/

		/*level 2 question 3
		Scanner input = new Scanner(System.in);
		double perimeter;
		System.out.println("enter the perimeter of the square");
		perimeter = input.nextDouble() *1.0;
		System.out.println("the side length of the square = " + (perimeter/4));				
		input.close();
		*/
		
	
		//level 3 question 1
		Scanner input = new Scanner(System.in);
		double celsius,fahrenheitres;
		System.out.println("enter the celsius value");
		celsius = input.nextDouble() *1.0;
		fahrenheitres = (celsius * (9/5)) +32 ;
		System.out.println(celsius + " degrees C in Fahrenheit = " + fahrenheitres);
		input.close();

		}}

