package day41;

import org.testng.annotations.Test;

/*
1)open app
2)Login
3)Logout
/*
 * 
 */

// -4 -5 -2 -1 0 1 2 3 4  5




public class FirsttestCase
{
	//@Test(priority=3)
  void openapp()
     {
		 System.out.println("opening application....");
      }
    //@Test(priority=5)
	 void login()
	 {
		 System.out.println("login to application....");
		 
	 }
	 //@Test(priority=-1)
	 void logout()
	 {
		 System.out.println("logout to application....");
	 
 }
 
}