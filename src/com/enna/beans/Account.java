package com.enna.beans;

import com.enna.publisher.AccountEventPublisher;

public class Account {
	private AccountEventPublisher publisher;
	
	public AccountEventPublisher getPublisher() {
		return publisher;
	}
	public void setPublisher(AccountEventPublisher publisher) {
		this.publisher = publisher;
	}
	public void createAccount() {
		System.out.println("*****Account created*****");
		publisher.publish("account created");
	}
	public void searchAccount() {
		System.out.println("*****Account identified*****");
		publisher.publish("account identified");
	}
	public void updateAccount() {
		System.out.println("*****Account updated*****");
		publisher.publish("account updated");
	}
	public void deleteAccount() {
		System.out.println("*****Account deleted*****");
		publisher.publish("account deleted");
	}
}
