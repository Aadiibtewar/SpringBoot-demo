package com.ai.interceptordemo.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import com.ai.interceptordemo.interceptor.AuthenticationInterceptor;
import com.ai.interceptordemo.interceptor.AuthorizationInterceptor;
import com.ai.interceptordemo.interceptor.LoggingInterceptor;

@Configuration
public class WebConfig implements WebMvcConfigurer {

	public LoggingInterceptor loggingInterceptor;
	public AuthenticationInterceptor authenticationInterceptor;
	public AuthorizationInterceptor authorizationInterceptor;
	
	public WebConfig(LoggingInterceptor loggingHandler,
			AuthenticationInterceptor authenticationInterceptor,
			AuthorizationInterceptor authorizationInterceptor) {
		this.loggingInterceptor=loggingHandler;
		this.authenticationInterceptor=authenticationInterceptor;
		this.authorizationInterceptor = authorizationInterceptor;
	}
	
	@Override
	public void addInterceptors(InterceptorRegistry registry) {
		registry.addInterceptor(loggingInterceptor).addPathPatterns("/api/**").order(3);		//addpatterns use if we want for specific endpoints interceptor will work
		
		
		registry.addInterceptor(authenticationInterceptor).addPathPatterns("/api/**")
				.excludePathPatterns("/api/auth/login","/api/public").order(1);// if we want exclude for endpoints
		
		registry.addInterceptor(authorizationInterceptor).addPathPatterns("/api/admin/**").order(2);  //order is used to chaining or to make which interceptor should use first
		
	}
	
}
