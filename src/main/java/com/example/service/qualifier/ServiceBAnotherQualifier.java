package com.example.service.qualifier;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import jakarta.inject.Qualifier;

//ServiceBImpleをインジェクトする際に型解決できるようにするためのアノテーション
//ServiceBImpleとServiceBImpleAnotherをマッピングする

//@Qualifier：CDI限定子であることを示す
@Qualifier
@Retention(RetentionPolicy.RUNTIME)
//@Target：CDI限定子が適用可能な個所を表す
@Target({ElementType.METHOD, ElementType.FIELD, ElementType.PARAMETER, ElementType.TYPE})
public @interface ServiceBAnotherQualifier {

}
