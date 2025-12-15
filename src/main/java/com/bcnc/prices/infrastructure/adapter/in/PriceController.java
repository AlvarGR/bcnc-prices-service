package com.bcnc.prices.infrastructure.adapter.in;

import com.bcnc.prices.application.dto.PriceResponseDto;
import com.bcnc.prices.domain.model.Price;
import com.bcnc.prices.domain.service.PriceService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/prices")
public class PriceController {

	private final PriceService service;

	public PriceController(PriceService service) {
		this.service = service;
	}

	@GetMapping
	public PriceResponseDto getPrice(@RequestParam LocalDateTime date, @RequestParam Long productId,
			@RequestParam Long brandId) {
		Price price = service.getPrice(date, productId, brandId);
		return PriceResponseDto.from(price);
	}
}