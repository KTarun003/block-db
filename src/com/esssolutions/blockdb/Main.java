package com.esssolutions.blockdb;

public class Main implements Runnable {

	private Thread thread;
	private boolean running;

	public static void main(String[] args) {
		new Main().start();
	}

	public void start(){
		running = true;
		thread = new Thread(this,"Block-Db Server");
		thread.start();
	}

	public void init(){
		System.out.print(" Database Initialising ... ");
		try{
			Thread.sleep(5000);
		}catch (InterruptedException e){
			System.out.println(e.getMessage());
		}
		System.out.print("\r Database Initialised \n");
	}

	@Override
	public void run() {
		init();
		while (running){
			String anim= "|/-\\";
			for (int x =0 ; x < 100 ; x++) {
				try{
					String data = "\r" + " Database is running " + anim.charAt(x % anim.length());
					System.out.write(data.getBytes());
					Thread.sleep(100);
				}catch (Exception e){
					System.out.println(e.getMessage());
				}

			}
		}
	}
}
