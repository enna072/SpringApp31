package com.enna.eventhandler;

import org.springframework.context.ApplicationListener;

import com.enna.event.AccountEvent;

public class AccountEventHandler implements ApplicationListener<AccountEvent> {

	@Override
	public void onApplicationEvent(AccountEvent event) {
			event.generateLog();
		
	}

}
