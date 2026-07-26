

import org.testng.annotations.Test;
	public class Group1{
		@Test(groups = {"Smoke", "Regression"})
		public void login()
		{
			System.out.println("login");
			
		}
		@Test(groups = "Smoke")
		public void logout()
		{
			System.out.println("loguot");
			
		}
		@Test(groups = "Regression")
		public void payment()
		{
			System.out.println("payment");
			
		}
		@Test(groups = "Regression")
		public void profileUpdate()
		{
			System.out.println("profileUpdate");
			
		}
		@Test(groups = "Regression")
		public void searchProduct()
		{
			System.out.println("searchProduct");
			
		}
	}
	
