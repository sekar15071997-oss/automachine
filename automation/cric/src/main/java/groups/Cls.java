package groups;

import org.testng.annotations.Test;

public class Cls {
	@Test(groups="number1")
	public void input2()
	{
		String username="dhana";
		long  number=123456789l;
		System.out.println("username :"+username);
		System.out.println("mobile number :"+number);
		
	}
	@Test(groups="number2")
	public void input3()
	{
		int otp=1234;
		System.out.println("otp :"+otp);
	}
	@Test(groups="number3")
	public void add() {
	int a=21;
	int b=32;
	int c=a+b;
	System.out.println("add :"+c);
	}
	@Test(groups="number3")
	public void sub() {
		int a=345;
		int b=432;
		int c=a-b;
		System.out.println("sub :"+c);
		
		
	}
	@Test(groups="number4")
	public void mul()
	{
		int a=34;
		int b=90;
		int c=a*b;
		System.out.println("mul :"+c);
	}
}
