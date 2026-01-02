package com.example.controller;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import com.example.producer.Manager;

@RequestScoped
@Path("/producer")
public class ProducerController {
	
	@Inject
	private Manager manager;
	
	@GET
	@Produces(MediaType.APPLICATION_JSON)
	@Path("/producer")
	public String producer() {
		return manager.getMsg();
	}

}
