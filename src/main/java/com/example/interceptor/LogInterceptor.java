package com.example.interceptor;

import java.lang.reflect.Method;
import java.time.LocalDateTime;
import java.util.logging.Level;
import java.util.logging.Logger;

import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

//インターセプタ：処理の前後に処理を加える仕組み
//デコレータ：機能追加を行う仕組み

//インターセプタクラスであることを明示
@Interceptor
public class LogInterceptor {
	
	private static final Logger logger = Logger.getLogger(LogInterceptor.class.getName());
	
	//引数無しコンストラクタは必須
	public LogInterceptor() {}
	
	//インターセプタクラスのメソッドに付与するアノテーション
	//@AroundInvoke：対象=ビジネスメソッド、タイミング=メソッドの前後
	//@AroundTimeout：対象=タイムアウト、タイミング=timeoutメソッドの前後
	//@PostConstruct：対象=ライフサイクル、タイミング=
	//@PreDestroy：対象=ライフサイクル、タイミング=オブジェクトがコンテナから削除される前
	//@AroundConstruct：対象=ライフサイクル、タイミング=コンストラクタ実行前後
	
	@AroundInvoke
	//InvocationContext context：インターセプタの対象となるオブジェクト情報を保持
	public Object execWriteLog(InvocationContext context) {
		
		//処理対象のクラスを取得
		Class clazz = context.getMethod().getDeclaringClass();
		//処理対象のメソッドを取得
		Method method = context.getMethod();
		
		//実行前の時間を取得
		LocalDateTime beforeExec = LocalDateTime.now();
		
		//実行前ログ
		logger.log(Level.INFO, beforeExec + ",処理対象クラス: " + clazz + ",処理対象メソッド" + method + "の処理を開始します。");
		
		Object obj = null;
		
		try {
			//対象メソッド実行
			obj = context.proceed();
			
			//実行後ログ
			LocalDateTime afterExec = LocalDateTime.now();
			logger.log(Level.INFO, afterExec + ",処理対象クラス: " + clazz + ",処理対象メソッド" + method + "の処理を終了します。");
			
		}catch(Exception e) {
			//異常終了時
			LocalDateTime errorExec = LocalDateTime.now();
			logger.log(Level.WARNING, e.getMessage());
			logger.log(Level.WARNING, errorExec + ",処理対象クラス: " + clazz + ",処理対象メソッド" + method + "の処理を異常終了します。");
		}
		
		return obj;
		
	}

}
