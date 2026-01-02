package com.example.event.observes;

import java.util.logging.Level;
import java.util.logging.Logger;

import jakarta.enterprise.context.Dependent;
import jakarta.enterprise.event.Observes;

import com.example.dto.EventDtoA;
import com.example.dto.EventDtoB;
import com.example.event.qualifier.EventB1Qualifier;
import com.example.event.qualifier.EventB2Qualifier;

//イベント処理を実施するオブザーバクラス
@Dependent
public class EventHandler {
	
	private static final Logger logger = Logger.getLogger(EventHandler.class.getName());
	
	//@Observesアノテーションを引数に設定
	public void doEventA(@Observes EventDtoA event) {
		
		logger.log(Level.INFO, "EventA実施（オブザーバクラス）");
		logger.log(Level.INFO, event.getMsg());
		
	}
	
	
	//@Observesアノテーション、@EventB1Qualifierアノテーションを引数に設定
	public void doEventB1(@Observes @EventB1Qualifier EventDtoB event) {
		
		logger.log(Level.INFO, "EventB-1実施（オブザーバクラス）");
		logger.log(Level.INFO, event.getMsg());
		
	}
	
	//@Observesアノテーション、@EventB2Qualifierアノテーションを引数に設定
	public void doEventB2(@Observes @EventB2Qualifier EventDtoB event) {
		
		logger.log(Level.INFO, "EventB-2実施（オブザーバクラス）");
		logger.log(Level.INFO, event.getMsg());
		
	}

}
