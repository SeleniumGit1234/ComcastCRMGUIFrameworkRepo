package org2;

import java.util.Date;

import org.testng.annotations.Test;

public class createContactTest {
	@Test
	public void creContactTest()
	{
	
			String time=new Date().toString().replace(" ","_").replace(":", "_");
			System.out.println(time);
			
		}
		@Test
		public void modifyContactTest()
		{
			String time=new Date().toString().replace(" ","_").replace(":", "_");
			System.out.println(time);
			
		}

	}


