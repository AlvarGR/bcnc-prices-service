package com.bcnc.prices.infrastructure.persistence.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "PRICES")
public class PriceEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private Long brandId;
	private Long productId;
	private Long priceList;
	private Integer priority;
	private BigDecimal price;
	private String currency;
	private LocalDateTime startDate;
	private LocalDateTime endDate;

	protected PriceEntity() {
	}

	public PriceEntity(Long brandId, Long productId, Long priceList, Integer priority, BigDecimal price,
			String currency, LocalDateTime startDate, LocalDateTime endDate) {
		this.brandId = brandId;
		this.productId = productId;
		this.priceList = priceList;
		this.priority = priority;
		this.price = price;
		this.currency = currency;
		this.startDate = startDate;
		this.endDate = endDate;
	}

	public Long getBrandId() {
		return brandId;
	}

	public Long getProductId() {
		return productId;
	}

	public Long getPriceList() {
		return priceList;
	}

	public Integer getPriority() {
		return priority;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public String getCurrency() {
		return currency;
	}

	public LocalDateTime getStartDate() {
		return startDate;
	}

	public LocalDateTime getEndDate() {
		return endDate;
	}
}