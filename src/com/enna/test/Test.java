package com.enna.test;

import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.enna.beans.Account;

public class Test {

	public static void main(String[] args) throws Exception  {
		ConfigurableApplicationContext context=new ClassPathXmlApplicationContext("/com/enna/resources/applicationContext.xml");
		Account acc=(Account) context.getBean("account");
		acc.createAccount();
		acc.searchAccount();
		acc.updateAccount();
		acc.deleteAccount();
		
	}

}
