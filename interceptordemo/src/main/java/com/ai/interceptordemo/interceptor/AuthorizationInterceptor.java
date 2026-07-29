package com.ai.interceptordemo.interceptor;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;
import org.springframework.web.servlet.HandlerInterceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class AuthorizationInterceptor implements HandlerInterceptor{

	
	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
			throws Exception {
		
		String userRole = request.getHeader("x-user-role");
		
		if(userRole == null || !userRole.equals("ADMIN")) {
			response.setStatus(HttpServletResponse.SC_FORBIDDEN);
			response.setContentType("application/json");
			
			response.getWriter().write("""
					{
						"message":"You are not authorized to perform this action
					}
					""");
			return false;
		}
		
		return true;
	}
}
