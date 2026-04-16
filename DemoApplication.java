package com.example.demo;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class DemoApplication {

	public static void main(String[] args) {
		AnnotationConfigApplicationContext annot = new AnnotationConfigApplicationContext(StudentConfig.class);
		 College c1 = annot.getBean("col1", College.class);
		 System.out.println(c1);

		Student s = c1.getS1();
        System.out.println(s);
	}
}
