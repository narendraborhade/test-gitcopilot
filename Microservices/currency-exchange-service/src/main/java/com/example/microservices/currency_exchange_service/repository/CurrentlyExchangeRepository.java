package com.example.microservices.currency_exchange_service.repository;

import com.example.microservices.currency_exchange_service.CurrencyExchange;
import org.springframework.boot.autoconfigure.kafka.KafkaProperties;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CurrentlyExchangeRepository extends JpaRepository<CurrencyExchange, Long> {

    CurrencyExchange findByFromAndTo(String from, String to);

}
