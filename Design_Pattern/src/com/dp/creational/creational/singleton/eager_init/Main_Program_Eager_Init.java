package com.dp.creational.creational.singleton.eager_init;

import com.dp.creational.creational.singleton.eager_init.impl.Singleton_Eager_Init;

public class Main_Program_Eager_Init {

	public static void main(String[] args) {

		eager_initialization();
	}

	/**
	 * 
	 */
	private static void eager_initialization() {

		Singleton_Eager_Init obj = Singleton_Eager_Init.getInstance();

		obj.setName("A Simple Singleton Object");
		obj.setId("87a1c2");

		System.out.println(obj);

		obj.setName("A Simple Singleton Object - Again");
		obj.setId("a7cad22");

		System.out.println(obj);

		/**
		 * Try Another Instance for the same class
		 * 
		 * - Result : Error
		 */
//		Single_Object_Class try_to_create_obj = new Single_Object_Class();

	}
}
