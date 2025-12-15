package com.bcnc.prices.domain.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Price {

	private Long productId;
	private Long brandId;
	private Long priceList;
	private LocalDateTime startDate;
	private LocalDateTime endDate;
	private BigDecimal price;
	private String currency;

	public Price(Long productId, Long brandId, Long priceList, LocalDateTime startDate, LocalDateTime endDate,
			BigDecimal price, String currency) {
		this.productId = productId;
		this.brandId = brandId;
		this.priceList = priceList;
		this.startDate = startDate;
		this.endDate = endDate;
		this.price = price;
		this.currency = currency;
	}

	public Long getProductId() {
		return productId;
	}

	public Long getBrandId() {
		return brandId;
	}

	public Long getPriceList() {
		return priceList;
	}

	public LocalDateTime getStartDate() {
		return startDate;
	}

	public LocalDateTime getEndDate() {
		return endDate;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public String getCurrency() {
		return currency;
	}
}