package com.esssolutions.blockdb;

import com.esssolutions.blockdb.core.auth.User;

import java.io.Console;
import java.util.Scanner;

public class Main implements Runnable {

	private Thread thread;
	private boolean running;
	private Scanner scanner;

	public static void main(String[] args) {
		new Main().start();
	}

	public void start(){
		running = true;
		thread = new Thread(this,"Block-Db Server");
		thread.start();
	}

	public void init(){
		scanner = new Scanner(System.in);
		boolean isAuth = false;
		while (!isAuth){
			System.out.print(" Username : ");
			String user = scanner.next();
			System.out.print(" Password : ");
			String pass = scanner.next();
			isAuth = User.login(user,pass);
			Helpers.clearScreen();
		}

	}

	@Override
	public void run() {
		init();
		while (running){
			System.out.print("\ncmd > ");
			String cmd = scanner.next();

		}
	}
}
