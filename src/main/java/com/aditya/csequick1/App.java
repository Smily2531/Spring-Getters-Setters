package com.aditya.csequick1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        ApplicationContext cse=new AnnotationConfigApplicationContext(config.class);
       Csedata cd=(Csedata)cse.getBean("smily");
     System.out.println(cd);    
     Aimdata ai=(Aimdata)cse.getBean("puja");
     System.out.println(ai);
    }
}
