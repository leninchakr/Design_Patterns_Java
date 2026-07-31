package com.dp.creational.structural.adaptor;

import com.dp.creational.structural.adaptor.latest.PayD;
import com.dp.creational.structural.adaptor.latest.XpayTOPayDAdatptor;
import com.dp.creational.structural.adaptor.legacy.Xpay;
import com.dp.creational.structural.adaptor.legacy.XpayImpl;

public class Main_Program {

	public static void main(String[] args) {

		// Object for Xpay (OLD Interface)
		Xpay xpay = new XpayImpl();
		xpay.setCreditCardNo("4789565874102365");
		xpay.setCustomerName("Max Warner");
		xpay.setCardExpMonth("09");
		xpay.setCardExpYear("25");
		xpay.setCardCVVNo((short) 235);
		xpay.setAmount(2565.23);

		/**
		 * Adaptor for NEW Interface!
		 */
		PayD payD = new XpayTOPayDAdatptor(xpay);

		testPayD(payD);
	}

	private static void testPayD(PayD payD) {

		System.out.println(payD.getCardOwnerName());
		System.out.println(payD.getCustCardNo());
		System.out.println(payD.getCardExpMonthDate());
		System.out.println(payD.getCVVNo());
		System.out.println(payD.getTotalAmount());
	}

}
