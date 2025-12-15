package com.bcnc.prices.domain.service;

import com.bcnc.prices.domain.model.Price;
import com.bcnc.prices.domain.port.PriceRepositoryPort;
import com.bcnc.prices.exception.PriceNotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class PriceService {

	private final PriceRepositoryPort repository;

	public PriceService(PriceRepositoryPort repository) {
		this.repository = repository;
	}

	public Price getPrice(LocalDateTime date, Long productId, Long brandId) {
		return repository.findApplicablePrice(date, productId, brandId).orElseThrow(PriceNotFoundException::new);
	}
}