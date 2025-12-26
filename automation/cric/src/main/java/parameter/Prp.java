package parameter;

import org.testng.annotations.Test;

public class Prp {
	@Test(priority=0)
	public void pen() {
		System.out.println("i want buy pen");
	}
@Test(priority=-1)
public void book() {
	System.out.println("im reading the book");
}
@Test(priority=2)
public void bike() {
	System.out.println("im drive the bike");
}
@Test (priority=3,enabled=false)
public void cricket() {
	System.out.println("im playing cricket");
}
}
