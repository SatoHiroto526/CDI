package com.example.service;

import java.util.ArrayList;
import java.util.List;

import jakarta.enterprise.context.RequestScoped;

import com.example.dto.Dto;
import com.example.service.qualifier.ServiceBQualifier;

//CDI限定子を記載
@RequestScoped
@ServiceBQualifier
public class ServiceBImple implements ServiceB {

	@Override
	public List<Dto> getB() {
		
		List<Dto> listDto = new ArrayList<>();
		
		Dto dto1 = new Dto();
		dto1.setId(0);
		dto1.setMsg("ServiceBとServiceBImpl");
		
		Dto dto2 = new Dto();
		dto2.setId(1);
		dto2.setMsg("インターフェースと実装クラスが1対nの場合のインジェクションポイント型解決（CDI限定子）①");
		
		listDto.add(dto1);
		listDto.add(dto2);
		
		return listDto;
		
	}

}
