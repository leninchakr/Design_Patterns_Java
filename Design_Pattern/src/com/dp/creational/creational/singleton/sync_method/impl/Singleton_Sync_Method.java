package com.dp.creational.creational.singleton.sync_method.impl;

/**
 * Lazy Initialization Singleton
 * 
 * - Synchronized-Method
 * - volatile keyword
 */
public class Singleton_Sync_Method {

	// (1)
	private static volatile Singleton_Sync_Method INSTANCE;

	// (2)
	private Singleton_Sync_Method() {
		System.out.println("Object Created");
	}

	// (3) :: Block the Method for each thread.
	public static synchronized Singleton_Sync_Method getInstance() {

		if (INSTANCE == null) {
			INSTANCE = new Singleton_Sync_Method();
		}

		return INSTANCE;

	}

}
