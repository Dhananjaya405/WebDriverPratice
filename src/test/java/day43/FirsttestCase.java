package day43;
/*
1)open app
2)login 
3)logOut
*/

import org.testng.annotations.Test;
// -4 -5 -3 -1 0 1 2 3 
public class FirsttestCase {
	@Test(priority=1)
	void openapp()
	{
		System.out.println("Opening application..");
	}
	@Test(priority=2)
	void login()
	{
		System.out.println("Login to application");
		

	}
	@Test(priority=-4)
	void logout()
	{
		System.out.println("Logout application");
	}
}
