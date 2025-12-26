package groups;

import org.testng.annotations.Test;

public class Grp {
	@Test(groups="number1")
	public void add()
	{
		int a=190;
		int b=200;
		int c=a+b;
		System.out.println("add :"+c);
	}
@Test (groups="number1")
public void addition()
{
	int a=234;
	int b=20;
	int c=a+b;
	System.out.println("addition :"+c);
	
	
}

@Test (groups="number2")
public void sub() {
	int a=2000;
	int b=1234;
	int c=a-b;
	System.out.println("sub :"+c);
}

@Test(groups="number3")
public void mul()
{
	int a=34;
	int b=45;
	int c=a*b;
	System.out.println("mul :"+c);
}
}
