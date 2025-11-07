package com.BeanAnnotation;

import com.BeanAnnotation.Controller.BeanController;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class BeanAnnotationApplication {

	public static void main(String[] args) {
		ApplicationContext applicationContext=SpringApplication.run(BeanAnnotationApplication.class, args);
		BeanController beanController=applicationContext.getBean(BeanController.class);
		System.out.println(beanController.getController());

		//IOC container name
		BeanController beanController1=(BeanController)
				applicationContext.getBean("beanController");
		System.out.println("IOC : "+beanController1.getController());
	}

}
