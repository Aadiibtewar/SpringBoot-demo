package com.ai.filterdemo.filter;

import java.io.IOException;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

//@Component
//@Order(1)
public class AuthenticationFilter implements Filter{

	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {

		HttpServletRequest httpRequest = (HttpServletRequest) request;
		
		HttpServletResponse httpResponse = (HttpServletResponse) response;
	
		String token = httpRequest.getHeader("token");
		
		String apiKey = httpRequest.getHeader("x-api-key");
		
		if (token == null || !token.equals("12345")) {

			httpResponse.sendError(HttpServletResponse.SC_UNAUTHORIZED);
			httpResponse.getWriter().write("Invalid or missing token");
			return;
		}
		
		if(apiKey == null || !apiKey.equals("api123")) {
			
			httpResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
			httpResponse.setContentType("application/json");
			httpResponse.getWriter().write("{\r\n"
					+ "    \"message\":\"Invalid or missing api key\"\r\n"
					+ "}");
			return;
		}
		
		chain.doFilter(request, response);
		
	}

}
