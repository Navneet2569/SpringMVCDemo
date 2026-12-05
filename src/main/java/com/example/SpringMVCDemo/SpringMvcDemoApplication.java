package com.example.SpringMVCDemo;

import java.io.File;

import org.apache.catalina.Context;
import org.apache.catalina.LifecycleException;
import org.apache.catalina.startup.Tomcat;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;

import com.example.SpringMVCDemo.config.WebConfig;

public class SpringMvcDemoApplication {

	public static void main(String[] args) throws LifecycleException {

		// Embedded Tomcat configuration
		Tomcat tomcat = new Tomcat();
		tomcat.setPort(8080);
		tomcat.getConnector();

		String contextPath = "";

		String baseDoc = new File(
				"src/main/webapp").getAbsolutePath();

		Context context = tomcat.addContext(contextPath, baseDoc);

		// Spring IoC Container
		AnnotationConfigWebApplicationContext springContext = new AnnotationConfigWebApplicationContext();

		springContext.register(WebConfig.class);

		// Dispatcher Servlet
		DispatcherServlet dispatcherServlet = new DispatcherServlet(springContext);

		Tomcat.addServlet(context, "dispatcherServlet", dispatcherServlet);

		context.addServletMappingDecoded("/", "dispatcherServlet");

		// Start Tomcat
		tomcat.start();

		System.out.println("Tomcat started on port 8080");

		tomcat.getServer().await();
	}

	// Testing completed
	// Learned about JSP/HTML rendering with Spring MVC
}