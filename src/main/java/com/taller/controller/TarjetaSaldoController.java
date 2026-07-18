package com.taller.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.taller.dto.TarjetasSaldo;

@RequestMapping("api/")
@RestController
public class TarjetaSaldoController {

	
	//Devuelve el saldo de una tarjete de credito especifica
	@GetMapping(value="tarjetasaldos/{tarjetaId}")
	public List<TarjetasSaldo> getSaldo(@PathVariable("tarjetaId") Integer tarjetaId) {
		
		List<TarjetasSaldo> list = new ArrayList<TarjetasSaldo>();
		
		list.add(new TarjetasSaldo(1, 100.00D));
		list.add(new TarjetasSaldo(2, 100.00D));
		list.add(new TarjetasSaldo(3, 50.00D));
		list.add(new TarjetasSaldo(4, 50.00D));
		list.add(new TarjetasSaldo(5, 150.00D));
		list.add(new TarjetasSaldo(6, 300.00D));
		list.add(new TarjetasSaldo(7, 200.00D));
		list.add(new TarjetasSaldo(8, 150.00D));
		list.add(new TarjetasSaldo(9, 100.00D));
		list.add(new TarjetasSaldo(10, 200.00D));
		list.add(new TarjetasSaldo(11, 150.00D));
		list.add(new TarjetasSaldo(12, 350.00D));
		list.add(new TarjetasSaldo(13, 200.00D));
		list.add(new TarjetasSaldo(14, 300.00D));
		list.add(new TarjetasSaldo(15, 200.00D));
		list.add(new TarjetasSaldo(16, 50.00D));
		list.add(new TarjetasSaldo(17, 100.00D));
		list.add(new TarjetasSaldo(18, 300.00D));
		list.add(new TarjetasSaldo(19, 450.00D));
		list.add(new TarjetasSaldo(20, 700.00D));
		
		
		return list.stream()
				  .filter(filtro -> filtro.tarjetaId().equals(tarjetaId))
				  .collect(Collectors.toList());
		
	}

	
	
}
