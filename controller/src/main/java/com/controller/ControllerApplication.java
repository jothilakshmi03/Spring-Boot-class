package com.controller;

import com.controller.autoWiredController.ControllerAutowired;
import org.springframework.context.ApplicationContext;       // ✅ Correct import
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ControllerApplication {

	public static void main(String[] args) {
		ApplicationContext applicationContext =
				SpringApplication.run(ControllerApplication.class, args);

		// ✅ Correct bean retrieval
		ControllerAutowired controllerAutowired =
				applicationContext.getBean(ControllerAutowired.class);

		//IOC container object
		ControllerAutowired controllerAutowired1=(ControllerAutowired)
				applicationContext.getBean("controllerAutowired");

		//Customized class name
		ControllerAutowired controllerAutowired2=(ControllerAutowired)
				applicationContext.getBean("controllerAutowired");


		System.out.println(controllerAutowired.getController());
	}
}
