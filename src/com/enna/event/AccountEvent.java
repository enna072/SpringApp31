package com.enna.event;
import java.io.*;
import java.util.Date;

import org.springframework.context.ApplicationEvent;

public class AccountEvent extends ApplicationEvent {
	private String message;
	private static PrintWriter fos;
	
	static {
		try {
			fos=new PrintWriter(new FileOutputStream("E:/logs/log.txt",true));
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		Runtime.getRuntime().addShutdownHook(new Thread(()->{
			try {
				fos.close();
			}catch(Exception e) {
				e.printStackTrace();
			}
		}));
	}
	 
	public AccountEvent(Object source,String message) {
		super(source);
		this.message=message;
	}
	
	public void generateLog() {
		try {
			message=new Date().toString()+":"+message;
			fos.println(message);
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	

}
