package com.example.decrator;

import jakarta.enterprise.context.RequestScoped;
import jakarta.interceptor.Interceptors;

import com.example.interceptor.LogInterceptor;

@RequestScoped
@Interceptors(LogInterceptor.class)
public class TaxCalcImpl implements TaxCalc {

	@Override
	public int calc(int price) {
		return price;
	}

}
