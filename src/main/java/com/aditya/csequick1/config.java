package com.aditya.csequick1;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class config {
	//create objects for csedata
	@Bean
	public Csedata disp()
	{
		Csedata cd=new Csedata();
		cd.setPin(501);
		cd.setName("prasad");
		cd.setBranch("cse");
		return cd;
		
	}
	@Bean("smily")
	public Csedata disp1() {
		Csedata cs=new Csedata();
		cs.setPin(502);
		cs.setName("siri");
		cs.setBranch("aim");
		return cs;
	}
	@Bean("puja")
	public Aimdata disp2() {
		Aimdata al=new Aimdata(4094,"puja","Aiml");
		return al;
		
	}
    
}
