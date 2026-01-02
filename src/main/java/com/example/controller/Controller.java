package com.example.controller;

import java.util.List;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import com.example.dto.Dto;
import com.example.service.ServiceA;
import com.example.service.ServiceB;
import com.example.service.ServiceC;
import com.example.service.qualifier.ServiceBAnotherQualifier;
import com.example.service.qualifier.ServiceBQualifier;

@RequestScoped
@Path("/api")
public class Controller {
	
	//インターフェースと実装クラスが1対1の場合のインジェクションポイント型解決
	@Inject
	private ServiceA serviceA;
	
	//インターフェースと実装クラスが1対nの場合のインジェクションポイント型解決（CDI限定子）②
	//CDI限定子：ServiceBとマッピング
	@ServiceBQualifier
	@Inject
	private ServiceB serviceB;
	
	//インターフェースと実装クラスが1対nの場合のインジェクションポイント型解決（CDI限定子）②
	//CDI限定子：ServiceBAnotherとマッピング
	@ServiceBAnotherQualifier
	@Inject
	private ServiceB serviceBAnother;
	
	//インターフェースと実装クラスが1対nの場合のインジェクションポイント型解決（@Alternative）
	@Inject
	private ServiceC serviceC;
	
	@GET
	@Produces(MediaType.APPLICATION_JSON)
	@Path("/getA")
	public List<Dto> getA() {
		return serviceA.getA();
	}
	
	@GET
	@Produces(MediaType.APPLICATION_JSON)
	@Path("/getB")
	public List<Dto> getB() {
		return serviceB.getB();
	}
	
	@GET
	@Produces(MediaType.APPLICATION_JSON)
	@Path("/getBAnother")
	public List<Dto> getBAnother() {
		return serviceBAnother.getB();
	}
	
	@GET
	@Produces(MediaType.APPLICATION_JSON)
	@Path("/getC")
	public List<Dto> getC() {
		return serviceC.getC();
	}

}
