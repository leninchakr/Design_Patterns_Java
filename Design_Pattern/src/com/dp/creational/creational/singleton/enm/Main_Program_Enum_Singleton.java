package com.dp.creational.creational.singleton.enm;

import com.dp.creational.creational.singleton.enm.impl.Singleton_Enum;

public class Main_Program_Enum_Singleton {

	public static void main(String[] args) {

		Thread t1 = new Thread(() -> {

			Singleton_Enum obj1 = Singleton_Enum.INSTANCE;

			obj1.setName("Thread-1");

			System.out.println(obj1);

		}, "Thread-1");

		Thread t2 = new Thread(() -> {

			Singleton_Enum obj2 = Singleton_Enum.INSTANCE;

			obj2.setName("Thread-2");

			System.out.println(obj2);

		}, "Thread-2");

		t1.start();
		t2.start();

	}
}