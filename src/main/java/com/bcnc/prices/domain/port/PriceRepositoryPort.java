package com.bcnc.prices.domain.port;

import com.bcnc.prices.domain.model.Price;

import java.time.LocalDateTime;
import java.util.Optional;

public interface PriceRepositoryPort {
	Optional<Price> findApplicablePrice(LocalDateTime date, Long productId, Long brandId);
}