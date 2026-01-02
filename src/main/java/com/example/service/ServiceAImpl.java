package com.example.service;

import java.util.ArrayList;
import java.util.List;

import jakarta.enterprise.context.RequestScoped;
import jakarta.interceptor.Interceptors;

import com.example.dto.Dto;
import com.example.interceptor.LogInterceptor;

@RequestScoped
//インターセプタ指定（アノテーションで指定）
@Interceptors(LogInterceptor.class)
public class ServiceAImpl implements ServiceA {

	@Override
	public List<Dto> getA() {
		
		List<Dto> listDto = new ArrayList<>();
		
		Dto dto1 = new Dto();
		dto1.setId(0);
		dto1.setMsg("ServiceAとServiceAImpl");
		
		Dto dto2 = new Dto();
		dto2.setId(1);
		dto2.setMsg("インターフェースと実装クラスが1対1の場合のインジェクションポイント型解決");
		
		listDto.add(dto1);
		listDto.add(dto2);
		
		return listDto;
	}

}
