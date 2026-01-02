package com.example.producer;

import java.io.IOException;
import java.io.InputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.Dependent;
import jakarta.enterprise.context.RequestScoped;
import jakarta.enterprise.inject.Disposes;
import jakarta.enterprise.inject.Produces;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.mybatis.cdi.SessionFactoryProvider;


//Managerクラスの取得するためのプロデューサー兼ディスポージャー
@Dependent
public class ManagerProducer {
	
	private Manager manager;
	
	private static final Logger logger = Logger.getLogger(ManagerProducer.class.getName());
	
	
	//プロデューサーメソッドのスコープには特に注意
	//様々なスコープのビーンに呼び出されるため、@Dependentのままだとプロデューサーメソッドで返すオブジェクトのスコープが変わる。
	@RequestScoped
	//jakarta.enterprise.inject.Producesアノテーション
	@Produces
	public Manager createManager() {
		
		this.manager = new Manager();
		
		logger.log(Level.INFO, "プロデューサーメソッド実行");
		manager.produceMsg("プロデューサーによりManager作成");
		return manager;
		
	}
	
	//ディスポーザーメソッド
	//プロデューサーメソッドで作成したメソッドの終了処理を書く
	//@Disposesアノテーション：対応するプロデューサーメソッドを介してオブジェクトを取得するため、プロデューサーメソッドとディスポーザーメソッドメソッドでは同じオブジェクトを扱う。
	//プロデューサーで作成されたCDIビーン（Manager）がRequestScopedのため、Disposeはリクエスト終了時に実行される。
	public void closeManager(@Disposes Manager manager) {
		logger.log(Level.INFO, "ディスポーザーメソッド実行");
		manager.disposeMsg();
	}
	
	//MyBatisのSqlSessionFactoryのProducer
	//MyBatisのSessionFactoryProducerなど、アプリケーション単位で動作させるプロデューサーは@ApplicationScopedにする。
	@ApplicationScoped
	@Produces
	@SessionFactoryProvider
	public  SqlSessionFactory produceFactory() throws IOException  {
		InputStream fileStream = Resources.getResourceAsStream("mybatis-config.xml");
		return new SqlSessionFactoryBuilder().build(fileStream);
	}
	

}
