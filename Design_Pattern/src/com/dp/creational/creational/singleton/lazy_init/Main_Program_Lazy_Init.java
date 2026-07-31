package com.dp.creational.creational.singleton.lazy_init;

import com.dp.creational.creational.singleton.lazy_init.impl.Singleton_Lazy_Init;

public class Main_Program_Lazy_Init {

	public static void main(String[] args) {

		// (1) Create Thread-1
		Thread t1 = new Thread(() -> {

			Singleton_Lazy_Init obj1 = Singleton_Lazy_Init.getInstance();

			System.out.println("Thread 1 : " + obj1);
		});

		// (2) Create Thread-2
		Thread t2 = new Thread(() -> {

			Singleton_Lazy_Init obj2 = Singleton_Lazy_Init.getInstance();

			System.out.println("Thread 2 : " + obj2);
		});

		// (3) Start Both Threads
		t1.start();
		t2.start();

		/**
		 * What we expect:
		 * 
		 * Object Created.
		 * 
		 * Thread 1 : LazySingleton@5e91993f Thread 2 : LazySingleton@5e91993f
		 * 
		 */

		/* @formatter:off */
		/**
		 * 
		 * But What Happens is following,
		 * 
		 * - Context switch - Both threads can be enter into if(INSTANCE == null) and
		 * returns true. - So both threads will have each object.
		 * 
		 * We Get:
		 * 
		 * Object Created 
		 * Object Created 
		 * 
		 * Thread 2 :
		 * com.dp.creational.creational.singleton.lazy_init.impl.Singleton_Lazy_Init@
		 * 26817812 
		 * 
		 * Thread 1 :
		 * com.dp.creational.creational.singleton.lazy_init.impl.Singleton_Lazy_Init@
		 * 4bd8c380
		 * 
		 * => Singleton is broken!
		 * 
		 * 		 * What Happens during object creation.
		 * 
		 * 1. Read INSTANCE
		 * 2. Compare with null
		 * 3. Create object
		 * 4. Assign reference
		 * 
		 * => A thread switch can happen between any of these steps.
		 * 
		 * Solution: To avoid this race condition, we need to make sure only one thread can create the Singleton object at a time.
		 * 
		 */
		/* @formatter:on */

	}
}
