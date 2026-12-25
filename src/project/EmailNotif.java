package project;

import java.util.Properties;
import javax.mail.*;
import javax.mail.internet.*;

public class EmailNotif {
    public static void sendEmail(String to, String name, String logId, String customerId) {
        final String from = System.getenv("GARAGE_MAIL_FROM");
        final String password = System.getenv("GARAGE_MAIL_PASSWORD");
        if (from == null || password == null) { System.err.println("Email disabled: missing configuration."); return; } // Use App Password if Gmail

        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        Session session = Session.getInstance(props,
            new Authenticator() {
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(from, password);
                }
            }
        );

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(from));
            message.setRecipients(
                Message.RecipientType.TO, InternetAddress.parse(to));
            message.setSubject("Transaction Completed");
            
            message.setText("Hi " + name + ",\n\n" +
                    "Thank you for your recent repair visit. We have recorded your transaction successfully.\n" +
                    "Your repair log with Log ID " + logId + " and Customer ID " + customerId + " has been marked as Completed.\n\n" +
                    "If you have any questions or need assistance, feel free to reach out to us.\n\n" +
                    "Best regards,\nJava Garage\n" + from);

            Transport.send(message);
            System.out.println("Notification sent.");
        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }
}