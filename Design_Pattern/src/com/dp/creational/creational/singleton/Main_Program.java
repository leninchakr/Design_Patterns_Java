package com.dp.creational.creational.singleton;

import com.dp.creational.creational.singleton.impl.Single_Object_Class;

public class Main_Program {

	public static void main(String[] args) {

		Single_Object_Class obj = Single_Object_Class.getInstance();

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
		Single_Object_Class try_to_create_obj = new Single_Object_Class();

	}
}
