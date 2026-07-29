package com.ai.interceptordemo.interceptor;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class LoggingInterceptor implements HandlerInterceptor {

	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
			throws Exception {
	/*	
		if (handler instanceof HandlerMethod handlerMethod ) {
			String controllerName = handlerMethod.getBeanType().getName();
			
			String methodName = handlerMethod.getMethod().getName();
			
			System.out.println("""
					controller name is :%s 
				 method name is : %s""".formatted(controllerName, methodName));
			}
		System.out.println("preHandle() called");*/
		
		System.out.println("<-------------incoming request----------->");
		System.out.println("Request method : " + request.getMethod());
		System.out.println("Reqest URI: "+request.getRequestURI());
		System.out.println("Query parameters: "+request.getQueryString());
		System.out.println("Client IP: "+request.getRemoteAddr());
		System.out.println("Token header: "+request.getHeader("token"));
		
		if(handler instanceof HandlerMethod handlerMethod) {
			System.out.println("Controller name: "+handlerMethod.getBeanType().getName());
			System.out.println("Method name: "+handlerMethod.getMethod().getName());
		}
		
		
		return true;
	}

//	@Override
//	public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler,
//			 ModelAndView modelAndView) throws Exception {
//		System.out.println("postHandler() called");
//	}

	@Override
	public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler,
			 Exception ex) throws Exception {

		System.out.println("Response Status: "+response.getStatus());
		
	}

}
