package com.club.util;

public class DuplicateRegistrationException extends Exception{
	
	public String toString() {
		return "Member already registered for this event";
	}
	

}
