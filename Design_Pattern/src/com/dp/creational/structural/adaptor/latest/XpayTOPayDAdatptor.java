package com.dp.creational.structural.adaptor.latest;

import com.dp.creational.structural.adaptor.legacy.Xpay;

public class XpayTOPayDAdatptor implements PayD {

	/**
	 * 1. Implements New Interface
	 */
	private String custCardNo;
	private String cardOwnerName;
	private String cardExpMonthDate;
	private Integer cVVNo;
	private Double totalAmount;

	private final Xpay xPay;

	/**
	 * 2. Get Old-Interface Object
	 */
	public XpayTOPayDAdatptor(Xpay xPay) {
		this.xPay = xPay;
		setProp();
	}

	/**
	 * 3. Conversion Between Old-Interface & New-Interface.
	 */
	private void setProp() {
		this.custCardNo = this.xPay
				.getCreditCardNo();
		this.cardOwnerName = this.xPay
				.getCustomerName();
		this.cardExpMonthDate = this.xPay
				.getCardExpMonth() + "/"
				+ this.xPay
						.getCardExpYear();
		this.cVVNo = this.xPay
				.getCardCVVNo()
				.intValue();
		this.totalAmount = this.xPay
				.getAmount();
	}

	@Override
	public String getCustCardNo() {
		return this.custCardNo;
	}

	@Override
	public String getCardOwnerName() {
		return this.cardOwnerName;
	}

	@Override
	public String getCardExpMonthDate() {
		return this.cardExpMonthDate;
	}

	@Override
	public Integer getCVVNo() {
		return this.cVVNo;
	}

	@Override
	public Double getTotalAmount() {
		return this.totalAmount;
	}

	@Override
	public void setCustCardNo(String custCardNo) {
		this.custCardNo = custCardNo;
	}

	@Override
	public void setCardOwnerName(String cardOwnerName) {
		this.cardOwnerName = cardOwnerName;
	}

	@Override
	public void setCardExpMonthDate(String cardExpMonthDate) {
		this.cardExpMonthDate = cardExpMonthDate;
	}

	@Override
	public void setCVVNo(Integer cVVNo) {
		this.cVVNo = cVVNo;
	}

	@Override
	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}

}
