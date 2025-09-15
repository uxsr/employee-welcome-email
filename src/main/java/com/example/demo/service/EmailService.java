package com.example.demo.service;

import com.example.demo.model.Employee;
import freemarker.template.Configuration;
import freemarker.template.Template;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import jakarta.mail.internet.MimeMessage;
import java.io.StringWriter;
import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmailService {

    private final JavaMailSender mailSender;
    private final Configuration freemarkerConfig;

    @Async
    public void sendWelcomeEmail(Employee employee) {
        try {
            log.info("Sending welcome email to: {}", employee.getEmail());
            
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setTo(employee.getEmail());
            helper.setSubject("Welcome to TechCorp - " + employee.getFirstName() + "!");
            helper.setFrom("hr@techcorp.com");

            String emailContent = processWelcomeTemplate(employee);
            helper.setText(emailContent, true);

            mailSender.send(message);
            log.info("Welcome email sent successfully to: {}", employee.getEmail());

        } catch (Exception e) {
            log.error("Failed to send welcome email to: {}, Error: {}", employee.getEmail(), e.getMessage());
        }
    }

    private String processWelcomeTemplate(Employee employee) throws Exception {
        Template template = freemarkerConfig.getTemplate("welcome-email.ftlh");

        Map<String, Object> model = new HashMap<>();
        model.put("employee", employee);
        model.put("companyName", "TechCorp Solutions");
        model.put("hrName", "Sarah Johnson");
        model.put("hrPosition", "HR Manager");
        model.put("hrEmail", "hr@techcorp.com");
        model.put("companyAddress", "123 Tech Street, Innovation City, TC 12345");

        StringWriter stringWriter = new StringWriter();
        template.process(model, stringWriter);
        return stringWriter.toString();
    }
}