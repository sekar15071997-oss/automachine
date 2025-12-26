package groups;

import org.testng.annotations.Test;

public class Cls2 {
@Test(groups="number1")
public void add()
{
	int a=10;
	int b=20;
	int c=a+b;
	System.out.println("add :"+c);
}
@Test(groups="number2")
public void sub()
{
	int a=23;
	int b=34;
	int c=a-b;
	System.out.println("sub :"+c);
	
}
@Test(groups="number2")
public void mul() {
	int a=45;
	int b=5;
	int c=a*b;
	System.out.println("mul :"+c);
}


}
