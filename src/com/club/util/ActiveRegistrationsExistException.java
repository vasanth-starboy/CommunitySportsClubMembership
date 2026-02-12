package com.club.util;

public class ActiveRegistrationsExistException extends Exception {
	public String toString() {
		return "Member has active/upcoming registrations";
	}

}
