package com.usermgmt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import jakarta.mail.internet.MimeMessage;


@Service
public class EmailService {
	
	@Autowired
	private JavaMailSender javaMailSender;
	
	boolean sendHtmlEmail(String to, String subject, String Body)
	{
		try {
			MimeMessage mimeMsg = javaMailSender.createMimeMessage();
			MimeMessageHelper mimeMsgHelper = new MimeMessageHelper(mimeMsg,true);
			
			mimeMsgHelper.setTo(to);
			mimeMsgHelper.setSubject(subject);
			mimeMsgHelper.setText(Body,true);
			
			javaMailSender.send(mimeMsg);
			
			return true;
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		
		return false;
	}
	
//	public void sendSimpleEmail(String to, String subject, String body) {
//
//        SimpleMailMessage message = new SimpleMailMessage();
//        message.setTo(to);
//        message.setSubject(subject);
//        message.setText(body);
//
//        javaMailSender.send(message);
//    }
	
}
