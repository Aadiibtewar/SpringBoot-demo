package com.demo.springCoreDemo;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration  	// used to tell spring it is configuration class 

@ComponentScan("com.demo") 	// tell spring whichever class has @Component scan those class in this pkg
//@Qualifier(Cash.class)
public class AppConfig {

}
