package com.api.jwt_token.util;

import com.api.jwt_token.dto.request.FormRequest;
import jakarta.activation.DataSource;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import jakarta.mail.util.ByteArrayDataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public class MailService {

    @Autowired
    private JavaMailSender sender;

    // gửi mail thông thường
    public void sendEmailNormal(String to, String subject, String content) {
        SimpleMailMessage mailMessage = new SimpleMailMessage();
        mailMessage.setSubject(subject);
        mailMessage.setTo(to);
        mailMessage.setText(content);
        mailMessage.setFrom("trung8d2005");
        sender.send(mailMessage);
    }

    // gửi nâng cao
    public void sendMailPro(FormRequest formRequest) throws MessagingException, IOException {
        MimeMessage message = sender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true);
        helper.setFrom("trung8d2005");
        helper.setTo(formRequest.getTo());
        helper.setCc(formRequest.getCc());
        helper.setSubject(formRequest.getSubject());
        String htmlContent = "<h1 style=\"color:red\">hello Trung</h1>" +
                "<p>" + formRequest.getContent() + "</p>";
        helper.setText(htmlContent, true);
        // gửi file
        for (MultipartFile file : formRequest.getFiles()) {
            String fileName = file.getName();
            DataSource dataSource = new ByteArrayDataSource(file.getBytes(), file.getContentType());
            helper.addAttachment(fileName, dataSource);
        }
        sender.send(message);
    }
}
