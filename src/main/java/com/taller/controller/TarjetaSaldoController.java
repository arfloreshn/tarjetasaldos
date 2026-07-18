package com.taller.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;

import com.taller.dto.TarjetasSaldo;
import com.taller.services.TarjetasSaldosServices;

import reactor.core.publisher.Flux;

@RequestMapping("api/")
@RestController
public class TarjetaSaldoController {

	
	@Autowired
	TarjetasSaldosServices services;
	
	//Devuelve el saldo de una tarjete de credito especifica
	@GetMapping(value="tarjetasaldos/{tarjetaId}")
	public Flux<TarjetasSaldo> getSaldo(@PathVariable("tarjetaId") Integer tarjetaId) {
		
		  return services.getSaldo(tarjetaId);
	}


	
}
