package com.nt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.nt.service.PurchesOrderImpl;

@SpringBootApplication
public class BootProj11SpringBootMalingApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext run = SpringApplication.run(BootProj11SpringBootMalingApplication.class, args);
		
		PurchesOrderImpl order = run.getBean(PurchesOrderImpl.class);
		
		try {
			
			String purches = order.purches(new String[]{"phone","Laptop","SmartWatch"}
					, new double[] {10000d,50000d,2000d}, new String[] {
							"ayadav447799@gmail.com","swamishivprasad9495@gmail.com"
					});
			System.out.println(purches);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}

}
