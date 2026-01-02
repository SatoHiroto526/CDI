package com.example.decrator;

import java.util.logging.Level;
import java.util.logging.Logger;

import jakarta.decorator.Decorator;
import jakarta.decorator.Delegate;
import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;

//インターセプタ：処理の前後に処理を加える仕組み
//デコレータ：機能追加を行う仕組み

//デコレータはbeanx.xmlに追加

//デコレータによって機能追加するクラスと同じインターフェースをimplements
@Dependent
//デコレータ宣言
@Decorator
public class TaxCalcDecorator implements TaxCalc {
	
	//デリゲートインジェクションポイント
	//implementsしているインターフェースをInjectする
	@Inject
	@Delegate
	private TaxCalc taxCalc;
	
	private static final Logger logger = Logger.getLogger(TaxCalcDecorator.class.getName());
	
	private static final double TAX_RATE = 0.1;

	@Override
	public int calc(int price) {
		
		logger.log(Level.INFO, "デコレータ開始");
		
		int beforeCalcPrice = taxCalc.calc(price);
		
		int afterCalcPrice = beforeCalcPrice + (int) (beforeCalcPrice * TAX_RATE);
		
		logger.log(Level.INFO, "デコレータ終了");
		
		return afterCalcPrice;
	}

}
