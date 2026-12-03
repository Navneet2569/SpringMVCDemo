package com.example.SpringMVCDemo;

import java.io.File;

import org.apache.catalina.Context;
import org.apache.catalina.startup.Tomcat;

public class SpringMvcDemoApplication {

	public static void main(String[] args) {
		// Boiler plate
		Tomcat tomcat = new Tomcat();
		tomcat.setPort(8080);
		tomcat.getConnector();
		String contextPath = "";
		String baseDoc = new File(System.getProperty("src/main/webapp")).getAbsolutePath();
		Context context = tomcat.addContext(contextPath, baseDoc);
	}

}
