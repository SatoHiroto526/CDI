package com.example.controller;

import java.util.logging.Level;
import java.util.logging.Logger;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.MediaType;

import com.example.event.EventBean;
import com.example.model.Model;

@RequestScoped
@Path("/event")
public class EventController {
	
	@Inject
	private EventBean eventBean;
	
	private static final Logger logger = Logger.getLogger(EventBean.class.getName());
	
	//curl例：curl -X POST http://localhost:8080/cdi/sample/event/doEvent -H "Content-Type: application/json" -d '{"mode":"A"}'
	@POST
	@Consumes(MediaType.APPLICATION_JSON)
	@Path("/doEvent")
	public void getA(Model model) {
		if (model.getMode().equals("A")) {
			eventBean.doEventA();
		} else if (model.getMode().equals("B-1")) {
			eventBean.doEventB1();
		} else if (model.getMode().equals("B-2")) {
			eventBean.doEventB2();
		} else {
			logger.log(Level.WARNING, "リクエストパラメータが不正です。");
		}
		
	}

}
