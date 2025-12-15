package com.bcnc.prices.application.dto;

import com.bcnc.prices.domain.model.Price;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class PriceResponseDto {

	public Long productId;
	public Long brandId;
	public Long priceList;
	public LocalDateTime startDate;
	public LocalDateTime endDate;
	public BigDecimal price;

	public static PriceResponseDto from(Price price) {
		PriceResponseDto dto = new PriceResponseDto();
		dto.productId = price.getProductId();
		dto.brandId = price.getBrandId();
		dto.priceList = price.getPriceList();
		dto.startDate = price.getStartDate();
		dto.endDate = price.getEndDate();
		dto.price = price.getPrice();
		return dto;
	}
}