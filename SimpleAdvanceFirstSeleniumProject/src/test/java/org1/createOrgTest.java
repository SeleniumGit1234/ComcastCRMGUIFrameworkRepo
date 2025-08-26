package org1;

import java.util.Date;

import org.testng.annotations.Test;

public class createOrgTest
{
	@Test
	public void creOrgTest()
	{
		String time=new Date().toString().replace(" ","_").replace(":", "_");
		System.out.println(time);
		
	}
	@Test
	public void modifyOrgTest()
	{
		String time=new Date().toString().replace(" ","_").replace(":", "_");
		System.out.println(time);
		
	}

}



