package com.aditya.csequick1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
	 public static void main(String[] args) {
	        System.out.println("=== Welcome to Lucky Winner Task Application ===");

	        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

	        // Fetch Students (Setter Injection)
	        Student s1 = (Student) context.getBean("student1");
	        Student s2 = (Student) context.getBean("student2");

	        System.out.println("Registered Students:");
	        System.out.println(s1);
	        System.out.println(s2);

	        // Fetch Lucky Winner (Constructor Injection)
	        LuckyWinner winner = (LuckyWinner) context.getBean("luckyWinner");
	        System.out.println("\n🎉 Lucky Winner of the Day:");
	        System.out.println(winner);
	}

}
