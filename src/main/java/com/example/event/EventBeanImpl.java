package com.example.event;

import java.util.logging.Level;
import java.util.logging.Logger;

import jakarta.enterprise.context.RequestScoped;
import jakarta.enterprise.event.Event;
import jakarta.inject.Inject;

import com.example.dto.EventDtoA;
import com.example.dto.EventDtoB;
import com.example.event.qualifier.EventB1Qualifier;
import com.example.event.qualifier.EventB2Qualifier;

//イベント発火元のCDIビーン
@RequestScoped
public class EventBeanImpl implements EventBean {
	
	//jakarta.enterprise.event.Eventインターフェースをインジェクト（イベント情報を格納するクラスはEventDtoA）
	@Inject
	private Event<EventDtoA> eventA;
	
	//jakarta.enterprise.event.Eventインターフェースをインジェクト（イベント情報を格納するクラスはEventDtoB）
	@Inject
	//EventDtoBを引数とするオブザーバが複数あるため、@Observes @EventB1Qualifier EventDtoBを指定したオブザーバのみ反応するようにフィルタリング
	@EventB1Qualifier
	private Event<EventDtoB> eventB1;
	
	//jakarta.enterprise.event.Eventインターフェースをインジェクト（イベント情報を格納するクラスはEventDtoB）
	@Inject
	//EventDtoBを引数とするオブザーバが複数あるため、@Observes @EventB1Qualifier EventDtoBを指定したオブザーバのみ反応するようにフィルタリング
	@EventB2Qualifier
	private Event<EventDtoB> eventB2;
	
	private static final Logger logger = Logger.getLogger(EventBeanImpl.class.getName());

	@Override
	public void doEventA() {
		
		logger.log(Level.INFO, "EventA実施（イベント発火元クラス）");
		
		//イベントを発火させる処理
		//イベント情報を作成
		EventDtoA event = new EventDtoA();
		event.setMsg("メッセージ：イベントA");
		
		//イベントの発火
		eventA.fire(event);

	}

	@Override
	public void doEventB1() {
	
		logger.log(Level.INFO, "EventB-1実施（イベント発火元クラス）");
		
		//イベントを発火させる処理
		//イベント情報を作成
		EventDtoB event = new EventDtoB();
		event.setMsg("メッセージ：イベントB-1");
		
		//イベントの発火
		eventB1.fire(event);
		
	}

	@Override
	public void doEventB2() {
		
		logger.log(Level.INFO, "EventB-2実施（イベント発火元クラス）");
		
		//イベントを発火させる処理
		//イベント情報を作成
		EventDtoB event = new EventDtoB();
		event.setMsg("メッセージ：イベントB-2");
		
		//イベントの発火
		eventB2.fire(event);
		
	}

}
