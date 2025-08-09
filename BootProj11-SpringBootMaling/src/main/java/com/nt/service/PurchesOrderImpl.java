package com.nt.service;

import java.util.Arrays;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import com.nt.BootProj11SpringBootMalingApplication;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service("PurcheService")
public class PurchesOrderImpl implements IPerchersOrder {

    private final BootProj11SpringBootMalingApplication bootProj11SpringBootMalingApplication;

	@Autowired
	private JavaMailSender sender;
	
	@Value("${spring.mail.username}")
	private String fromEmail;


    PurchesOrderImpl(BootProj11SpringBootMalingApplication bootProj11SpringBootMalingApplication) {
        this.bootProj11SpringBootMalingApplication = bootProj11SpringBootMalingApplication;
    }
	
	
	
	@Override
	public String purches(String[] items, double[] price, String[] toMails) throws Exception {
		
		double bill=0.0;
		for(double d :price) {
			bill+=d;
		}
		
		String msg=Arrays.toString(items)+ "With price "+Arrays.toString(price)+" Are purches with bill amount "+bill;
		
		String status=sendMail(msg, toMails);
		
		return msg+"------>"+status;
	}
	
	private String sendMail(String msg,String []toMails) throws Exception {
		
		MimeMessage message=sender.createMimeMessage();
		MimeMessageHelper helper=new MimeMessageHelper(message,true);
		helper.setFrom(fromEmail);
		helper.setCc(toMails);
		helper.setSubject("Open it to know it");
		helper.setSentDate(new Date());
		helper.setText(msg);
		helper.addAttachment("laptop.jpeg", new ClassPathResource("laptop.jpeg"));
		sender.send(message);
		

		return "mail sent";
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
