package com.example.service;

import java.util.ArrayList;
import java.util.List;

import jakarta.enterprise.context.RequestScoped;

import com.example.dto.Dto;
import com.example.service.qualifier.ServiceBAnotherQualifier;

@RequestScoped
//ステレオタイプは使用するビーンで上書き可能（上書きした後が優先される）
//CDI限定子を記載
@ServiceBAnotherQualifier
public class ServiceBImpleAnother implements ServiceB {

	@Override
	public List<Dto> getB() {
		
		List<Dto> listDto = new ArrayList<>();
		
		Dto dto1 = new Dto();
		dto1.setId(0);
		dto1.setMsg("ServiceBとServiceBImplAnother");
		
		Dto dto2 = new Dto();
		dto2.setId(1);
		dto2.setMsg("インターフェースと実装クラスが1対nの場合のインジェクションポイント型解決（CDI限定子）②");
		
		listDto.add(dto1);
		listDto.add(dto2);
		
		return listDto;
		
	}

}
