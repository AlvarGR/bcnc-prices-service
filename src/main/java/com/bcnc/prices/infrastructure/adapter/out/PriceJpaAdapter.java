package com.bcnc.prices.infrastructure.adapter.out;

import com.bcnc.prices.domain.model.Price;
import com.bcnc.prices.domain.port.PriceRepositoryPort;
import com.bcnc.prices.infrastructure.persistence.entity.PriceEntity;
import com.bcnc.prices.infrastructure.persistence.repository.SpringDataPriceRepository;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Optional;

@Component
public class PriceJpaAdapter implements PriceRepositoryPort {

	private final SpringDataPriceRepository repository;

	public PriceJpaAdapter(SpringDataPriceRepository repository) {
		this.repository = repository;
	}

	@Override
	public Optional<Price> findApplicablePrice(LocalDateTime date, Long productId, Long brandId) {
		return repository.findApplicablePrices(date, productId, brandId).stream().findFirst().map(this::toDomain);
	}

	private Price toDomain(PriceEntity entity) {
		return new Price(entity.getProductId(), entity.getBrandId(), entity.getPriceList(), entity.getStartDate(),
				entity.getEndDate(), entity.getPrice(), entity.getCurrency());
	}
}
