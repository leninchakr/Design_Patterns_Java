package com.dp.creational.creational.singleton.sync_block;

import com.dp.creational.creational.singleton.lazy_init.impl.Singleton_Lazy_Init;
import com.dp.creational.creational.singleton.sync_block.impl.Singleton_Sync_Block;

public class Main_Program_Sync_Block {

	public static void main(String[] args) {

		// (1) Create Thread-1
		Thread t1 = new Thread(() -> {

			Singleton_Sync_Block obj1 = Singleton_Sync_Block.getInstance();

			System.out.println("Thread 1 (safe 2) : " + obj1);
		});

		// (2) Create Thread-2
		Thread t2 = new Thread(() -> {

			Singleton_Sync_Block obj2 = Singleton_Sync_Block.getInstance();

			System.out.println("Thread 2 (safe 2) : " + obj2);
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
		 * Same is achived using 'Syncrhonized-Block'
		 */
		/* @formatter:on */

	}
}
