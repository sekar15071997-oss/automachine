package parameter;

import org.testng.annotations.Test;

public class Prio3 {
@Test(priority=-1)
public void tv()
{
	System.out.println("watching tv");
}
@Test(priority=1,enabled=false)
public void watch()
{
	System.out.println("want to buy watch");
}
@Test(priority=2)
public void bike()
{
	System.out.println("im driveing bike");
}
}
