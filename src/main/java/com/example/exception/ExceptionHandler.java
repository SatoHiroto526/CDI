package com.example.exception;

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class ExceptionHandler implements ExceptionMapper<Exception> {

	@Override
	public Response toResponse(Exception exception) {
		
		String msg = exception.getMessage();
		
		return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
				.entity(msg)
				.type(MediaType.APPLICATION_JSON)
				.build();
	}
	
	

}
