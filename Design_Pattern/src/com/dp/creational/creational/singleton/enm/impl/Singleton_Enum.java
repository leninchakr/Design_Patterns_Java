package com.dp.creational.creational.singleton.enm.impl;

public enum Singleton_Enum {

	INSTANCE;

	public void execute() {

		System.out.println("Running");

	}

	/***********************/
	private String name;

	public void setName(String name) {
		this.name = name;
	}

	public String getName() {
		return name;
	}

	/*************************/

	@Override
	public String toString() {

		return getClass().getName() + "@" + Integer.toHexString(hashCode());

	}

}
