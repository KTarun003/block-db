package com.esssolutions.blockdb.core.auth;

import java.util.Objects;

public class User {
	private static String userName;
	private static String password;

	public static boolean login(String user, String pass) {
		userName = "Admin";
		password = "admin007";
		return Objects.equals(user, userName) && pass.equals(password);
	}
}
