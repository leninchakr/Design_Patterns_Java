package com.dp.creational.structural.adaptor.legacy;

/**
 * API Interface provided by Old-Payment-Gateway Vendor
 */
public interface Xpay {

	public String getCreditCardNo();

	public String getCustomerName();

	public String getCardExpMonth();

	public String getCardExpYear();

	public Short getCardCVVNo();

	public Double getAmount();

	/**
	 * 
	 */

	public void setCreditCardNo(String creditCardNo);

	public void setCustomerName(String customerName);

	public void setCardExpMonth(String cardExpMonth);

	public void setCardExpYear(String cardExpYear);

	public void setCardCVVNo(Short cardCVVNo);

	public void setAmount(Double amount);

}
