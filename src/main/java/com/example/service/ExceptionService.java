package com.example.service;

import jakarta.enterprise.context.RequestScoped;
import jakarta.interceptor.Interceptors;

import com.example.interceptor.LogInterceptor;

@RequestScoped
@Interceptors(LogInterceptor.class)
public class ExceptionService {
	
	public void execException() {
		throw new RuntimeException("エラー発生");
	}

}
