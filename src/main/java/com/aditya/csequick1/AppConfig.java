package com.aditya.csequick1;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    // Setter Injection Example
    @Bean("student1")
    public Student studentBean1() {
        Student s1 = new Student();
        s1.setPin(501);
        s1.setName("Prasad");
        s1.setBranch("CSE");
        return s1;
    }

    @Bean("student2")
    public Student studentBean2() {
        Student s2 = new Student();
        s2.setPin(502);
        s2.setName("Siri");
        s2.setBranch("AIML");
        return s2;
    }

    // Constructor Injection Example
    @Bean("luckyWinner")
    public LuckyWinner luckyWinnerBean() {
        return new LuckyWinner(4094, "Puja", "Laptop 🎁");
    }
}
