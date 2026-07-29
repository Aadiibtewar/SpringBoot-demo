package com.ai.filterdemo.filter;

import java.io.IOException;

import org.springframework.stereotype.Component;
import org.springframework.web.util.ContentCachingResponseWrapper;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// it is not a good practice to modify Response body in filter , it just study purpose that we can modify
//@Component
public class ResponseBodyFilter implements Filter{

	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {
		
		HttpServletRequest httpServletRequest = (HttpServletRequest) request;
		
		HttpServletResponse httpServletResponse = (HttpServletResponse) response;
		
		ContentCachingResponseWrapper responseWrapper = new ContentCachingResponseWrapper(httpServletResponse);	 // create one wrapper to servlet response so dispatcherServlet treated it as originalresponse
		
		chain.doFilter(request, responseWrapper); 	//send to next filter
		
		byte[] originalByteBody  = responseWrapper.getContentAsByteArray(); // response got in  byteStream 
		
		String originalBody = new String(originalByteBody);	// convert it into string format
		
		String modifiedBody = """
				{"originalResponse":%s,
				"appName": "Student Management System "
				}
				
				""".formatted(originalBody);			// add modification as we need 
				
		responseWrapper.resetBuffer(); 		// reset all before content original content if we not reset stream it will concatinate with modified response , 
		responseWrapper.getWriter().write(modifiedBody);			// write modified body in wrapper
		
		responseWrapper.copyBodyToResponse();		// convert wrapper objrct to original response
	}

}
