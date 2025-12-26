package parameter;

import org.testng.annotations.Test;

public class Prio2 {
	@Test (priority=0)
	public void sachein()
	{
		System.out.println("sachein is a batsman");
	}
	@Test(priority=-1)
	public void dhoni()
	{
		System.out.println("dhoni is wicket keeper");
	}
	@Test (priority=2,enabled=false)
	public void bumra()
	{
		System.out.println("bumra is a bowler");
	}
	@Test(priority=1)
	public void jadeja()
	{
		System.out.println("jadeja is a allrounder");
	}

}
