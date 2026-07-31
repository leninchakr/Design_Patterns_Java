package com.dp.creational.creational.singleton.impl;

/*
 * Core Implementation idea : 
 * 
 * 	-	Make Constructor Private
 * 	-	Create only one object
 * 	-	Create a custom-method to return that single object
 *  -	Variables should not be static
 */
public class Single_Object_Class {

	/**
	 * (1) Private Constructor Prevents external object creation
	 */
	private Single_Object_Class() {

	}

	/**
	 * (2) Create One Instance and always return that instance
	 */
	private static final Single_Object_Class INSTANCE = new Single_Object_Class();

	/**
	 * (3) - Custom method for return FINAL-Intance
	 * 
	 * @return Object
	 */
	public static Single_Object_Class getInstance() {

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
