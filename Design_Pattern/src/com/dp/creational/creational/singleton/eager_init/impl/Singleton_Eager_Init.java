package com.dp.creational.creational.singleton.eager_init.impl;

/*
 * Type : Eager Initialization Singleton
 * 
 * Core Implementation idea : 
 * 
 * 	-	Make Constructor Private
 * 	-	Create only one object
 * 	-	Create a custom-method to return that single object
 *  -	Variables should not be static
 *  
 *  Disadvantage:
 *   - Object created even if never used
 */
public class Singleton_Eager_Init {

	/**
	 * (1) Private Constructor Prevents external object creation
	 */
	private Singleton_Eager_Init() {

	}

	/**
	 * (2) Create One Instance and always return that instance
	 */
	private static final Singleton_Eager_Init INSTANCE = new Singleton_Eager_Init();

	/**
	 * (3) - Custom method for return FINAL-Intance
	 * 
	 * @return Object
	 */
	public static Singleton_Eager_Init getInstance() {

		return INSTANCE;
	}

	/**
	 * (4) No Static! - Coz, values are for the object. NOT the class!
	 */
	private String name;
	private String id;

	/****************************************************************/

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Override
	public String toString() {
		return "Single_Object_Class : name = " + this.name + ", id : " + this.id;
	}
}
