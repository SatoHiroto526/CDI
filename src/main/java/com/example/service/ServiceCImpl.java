package com.example.service;

import java.util.ArrayList;
import java.util.List;

import jakarta.enterprise.context.RequestScoped;
import jakarta.enterprise.inject.Alternative;

import com.example.dto.Dto;

@RequestScoped
//@Alternativeアノテーションを利用したインジェクションポイントへの代入の選択
@Alternative
public class ServiceCImpl implements ServiceC {
		
	//本クラスは@Alternativeでインジェクションを不可能にした後、beans.smlでインジェクションを有効化

	@Override
	public List<Dto> getC() {
		
		List<Dto> listDto = new ArrayList<>();
		
		Dto dto1 = new Dto();
		dto1.setId(0);
		dto1.setMsg("ServiceCとServiceCImpl");
		
		Dto dto2 = new Dto();
		dto2.setId(1);
		dto2.setMsg("インターフェースと実装クラスが1対nの場合のインジェクションポイント型解決（@Alternative）");
		
		listDto.add(dto1);
		listDto.add(dto2);
		
		return listDto;
		
	}

}
