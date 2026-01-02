package com.example.controller;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import com.example.service.ExceptionService;

@RequestScoped
@Path("/exception")
public class ExceptionController {
	
	@Inject
	private ExceptionService service;
	
	@GET
	@Produces(MediaType.APPLICATION_JSON)
	@Path("/exception")
	public void getA() {
		service.execException();
	}

}
