package com.dp.creational.creational.singleton.sync_method;

import com.dp.creational.creational.singleton.lazy_init.impl.Singleton_Lazy_Init;
import com.dp.creational.creational.singleton.sync_method.impl.Singleton_Sync_Method;

public class Main_Program_Sync_Method {

	public static void main(String[] args) {

		// (1) Create Thread-1
		Thread t1 = new Thread(() -> {

			Singleton_Sync_Method obj1 = Singleton_Sync_Method.getInstance();

			System.out.println("Thread 1 (Safe 1) : " + obj1);
		});

		// (2) Create Thread-2
		Thread t2 = new Thread(() -> {

			Singleton_Sync_Method obj2 = Singleton_Sync_Method.getInstance();

			System.out.println("Thread 2  (Safe 1) : " + obj2);
		});

		// (3) Start Both Threads
		t1.start();
		t2.start();

		/* @formatter:off */
		/**
		 * What we expect:
		 * 
		 * Object Created.
		 * 
		 * Thread 1 : LazySingleton@5e91993f 
		 * Thread 2 : LazySingleton@5e91993f
		 * 
		 * Same is achived using 'Syncrhonized-Method'
		 */
		/* @formatter:on */

	}
}
