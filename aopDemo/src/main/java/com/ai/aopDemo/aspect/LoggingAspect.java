package com.ai.aopDemo.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import com.ai.aopDemo.dto.Student;


@Component
@Aspect
public class LoggingAspect {
	
	@Before("execution(String com.ai.aopDemo.service.StudentService.createStudent())")
	public void logBeforeMethod(JoinPoint joinPoint) {
		
		System.out.println(joinPoint.getTarget());		//get target class
		
//		 Object[] ar =joinPoint.getArgs();	//
//		 
//		 System.out.println(ar);
		
		System.out.println("Student is going to save");
//		return "Hello";		// if we add return it will ignore return statement execution flow go to target method
//		throw new RuntimeException();  but if there is exception occur then the execution stop
				
	}
	@AfterReturning("execution(String com.ai.aopDemo.service.StudentService.createStudent())")
	public void logAfterReturningMethod() {
		System.out.println("after returning method called");
//		if some exception occurred in target method then afterreturning method will not execute unless exception handled
		
	}
	
	@AfterThrowing("execution(String com.ai.aopDemo.service.StudentService.createStudent())")
	public void logAfterThrowingMethod() {
	
		// this method will execute only if exception occurred but this method will not responsible for exception handling
		System.out.println("after throwing method calling");
	}
	
	
	@After("execution(String com.ai.aopDemo.service.StudentService.createStudent())")
	public void LogAfterMethod() {
		
		System.out.println("After method is calling");
		// this method will called after the target method no matter any exception occurred or not
	}
	
	
	@Around("execution(* com.ai.aopDemo.service.StudentService.createStudent(..))")
	public Object logAroundMethod(ProceedingJoinPoint joinPoint) throws Throwable {
	/*
		System.out.println("Around method is calling");
		System.out.println("before target method");
		joinPoint.proceed(); // we have to tell method to call target method but it will consume the out put so we need to get the output
		System.out.println("starting : "+ joinPoint.getSignature().getName());
		long start = System.currentTimeMillis();
		Student student=   (Student) joinPoint.proceed(); // proceed return Object type so type cast it to Student type
		// if there is exception occurred in target method and it will propagate here so we can handle the exception in around method
		long duration = System.currentTimeMillis()-start;
		System.out.println(duration);
		System.out.println("after the target method");
		return student;
		*/
		
		System.out.println("starting : "+ joinPoint.getSignature().getName());
		
		try {
			Object result = joinPoint.proceed();
			System.out.println("Execution Succesfull!");
			return result; //this return in controller
		} catch (Exception e) {
			System.out.println("Exection Failed: "+ e.getMessage());
			throw e;		// if will throw in controller
			
		}finally {
			System.out.println("Exection completed!");
		}
		
		
	}
	
}
