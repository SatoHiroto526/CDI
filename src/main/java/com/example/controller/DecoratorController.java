package com.example.controller;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.MediaType;

import com.example.decrator.TaxCalc;
import com.example.model.Calc;

@RequestScoped
@Path("/decorator")
public class DecoratorController {
	
	@Inject
	private TaxCalc taxCalc;
	
	//curl例：curl -X POST http://localhost:8080/cdi/sample/decorator/calc -H "Content-Type: application/json" -d '{"price":"10000"}'
	@POST
	@Consumes(MediaType.APPLICATION_JSON)
	@Path("/calc")
	public int calc(Calc calc) {
		return taxCalc.calc(calc.getPrice());
	}

}
