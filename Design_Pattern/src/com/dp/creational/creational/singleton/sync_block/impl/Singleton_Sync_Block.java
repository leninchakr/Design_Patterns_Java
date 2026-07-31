package com.dp.creational.creational.singleton.sync_block.impl;

/**
 * Lazy Initialization Singleton
 * 
 * - Synchronized-block
 * - volatile keyword
 */
public class Singleton_Sync_Block {

	// (1)
	private static volatile Singleton_Sync_Block INSTANCE;

	// (2)
	private Singleton_Sync_Block() {
		System.out.println("Object Created");
	}

	// (3)
	public static Singleton_Sync_Block getInstance() {

		if (INSTANCE == null) {

			// (4) : Only creation is synchronized
			synchronized (Singleton_Sync_Block.class) {

				INSTANCE = new Singleton_Sync_Block();
			}

		}

		return INSTANCE;

	}

}
