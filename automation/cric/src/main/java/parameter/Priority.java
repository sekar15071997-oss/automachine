package parameter;

import org.testng.annotations.Test;

public class Priority {
	@Test(priority=1)
	public void cricket()
	{
		System.out.println("cricket practice");
	}
@Test(priority=0)
public void volleybale()
{
	System.out.println("volley ball playing");
}
@Test(priority=-1)
public void kabaddi()
{
	System.out.println("watching kabaddi");
}
	@Test(priority=2)
	public void basketball()
	{
		System.out.println("tomorrow basketball");
	}

}
