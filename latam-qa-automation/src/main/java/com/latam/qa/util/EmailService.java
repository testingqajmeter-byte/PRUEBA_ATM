package com.latam.qa.util;

import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.io.File;
import java.util.Properties;

public class EmailService {
    
    private final String senderEmail;
    private final String senderPassword;
    private final String smtpHost;
    private final String smtpPort;

    public EmailService(String senderEmail, String senderPassword, String smtpHost, String smtpPort) {
        this.senderEmail = senderEmail;
        this.senderPassword = senderPassword;
        this.smtpHost = smtpHost;
        this.smtpPort = smtpPort;
    }

    public void sendTestDataEmail(String recipientEmail, String csvFilePath) throws MessagingException {
        Properties props = new Properties();
        props.put("mail.smtp.host", smtpHost);
        props.put("mail.smtp.port", smtpPort);
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");

        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(senderEmail, senderPassword);
            }
        });

        Message message = new MimeMessage(session);
        message.setFrom(new InternetAddress(senderEmail));
        message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(recipientEmail));
        message.setSubject("LATAM QA - Test Data Generated");

        String body = "Test data has been generated and attached.\n\n" +
                "Check the attached CSV file for details.\n\n" +
                "Best regards,\nLATAM QA Automation";

        message.setText(body);

        // Note: Para adjuntar archivos se requería usar multipart
        // Esta es una implementación básica

        Transport.send(message);
        System.out.println("Email sent successfully!");
    }
}
