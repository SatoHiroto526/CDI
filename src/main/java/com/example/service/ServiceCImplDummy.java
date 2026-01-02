package com.example.service;

import java.util.List;

import jakarta.enterprise.context.RequestScoped;
import jakarta.enterprise.inject.Alternative;

import com.example.dto.Dto;

@RequestScoped
//@Alternativeアノテーションを利用したインジェクションポイントへの代入の選択
@Alternative
public class ServiceCImplDummy implements ServiceC {
	
	//本クラスはダミークラス

	@Override
	public List<Dto> getC() {
		return null;
	}

}
