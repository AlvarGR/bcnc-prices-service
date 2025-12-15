package com.bcnc.prices.infrastructure.config;

import com.bcnc.prices.infrastructure.persistence.entity.PriceEntity;
import com.bcnc.prices.infrastructure.persistence.repository.SpringDataPriceRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Configuration
public class DataInitializer {
	@Bean
	CommandLineRunner loadData(SpringDataPriceRepository repository) {
		return args -> repository.saveAll(List.of(
				new PriceEntity(1L, 35455L, 1L, 0, new BigDecimal("35.50"), "EUR",
						LocalDateTime.parse("2020-06-14T00:00:00"), LocalDateTime.parse("2020-12-31T23:59:59")),
				new PriceEntity(1L, 35455L, 2L, 1, new BigDecimal("25.45"), "EUR",
						LocalDateTime.parse("2020-06-14T15:00:00"), LocalDateTime.parse("2020-06-14T18:30:00")),
				new PriceEntity(1L, 35455L, 3L, 1, new BigDecimal("30.50"), "EUR",
						LocalDateTime.parse("2020-06-15T00:00:00"), LocalDateTime.parse("2020-06-15T11:00:00")),
				new PriceEntity(1L, 35455L, 4L, 1, new BigDecimal("38.95"), "EUR",
						LocalDateTime.parse("2020-06-15T16:00:00"), LocalDateTime.parse("2020-12-31T23:59:59")),
				new PriceEntity(2L, 12345L, 1L, 0, new BigDecimal("1230.00"), "EUR",
						LocalDateTime.parse("2020-06-01T00:00:00"), LocalDateTime.parse("2020-12-31T23:59:59"))));

	}
}