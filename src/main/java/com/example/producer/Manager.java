package com.example.producer;

import lombok.Getter;

@Getter
public class Manager {
	
	private String msg;
	
	public void produceMsg(String msg) {
		this.msg = "メッセージ:" + msg;
	}
	
	public void disposeMsg() {
		this.msg = "アプリケーション終了";
	}

}
