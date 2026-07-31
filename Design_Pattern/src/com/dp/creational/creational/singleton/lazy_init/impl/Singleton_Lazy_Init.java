package com.dp.creational.creational.singleton.lazy_init.impl;

/**
 * Lazy Initialization Singleton
 * 
 * Objective: Object created only when needed.
 * 
 * Problem: - Two threads can create two objects will be created
 * 
 * Disadvantage: - Not thread-safe.
 */
public class Singleton_Lazy_Init {

	// (1)
	private static Singleton_Lazy_Init INSTANCE;

	// (2)
	private Singleton_Lazy_Init() {
		System.out.println("Object Created");
	}

	// (3)
	public static Singleton_Lazy_Init getInstance() {

		if (INSTANCE == null) {
			INSTANCE = new Singleton_Lazy_Init();
		}

		return INSTANCE;

	}

}
