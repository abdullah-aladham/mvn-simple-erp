package com.abdullah_aladham;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;
//import org.junit.jupiter.api.Test;

import entities.User;

class UserModelTest {
	
	
private  User user =new User(1,"Obada","123456789","@obada","obada@example.com");
	

	@Test
	void TestgetId() throws Exception{
		
		int Actual=this.user.getId();
		assertEquals(1,Actual);
		
	}
	
	@Test
	void TestGetName() throws Exception {
		String Expected ="Obada";
		assertEquals(Expected,user.getName());
	}
//	@Test
//	void TestsetId(int newId) throws Exception {
//		// actual=user.setId(newId);
//		 assertEquals(newId,user.setId(newId));
//	}//This test is paused till i really learn how to deal with void function testing
	

}
