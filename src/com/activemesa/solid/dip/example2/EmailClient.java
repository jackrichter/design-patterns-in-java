package com.activemesa.solid.dip.example2;

/// # ***DIP - Dependency Inversion Principle (Example 2)***
/// ***An interface that defines what any email sending mechanism should be able to do.***\
/// ***This interface becomes the contract that both high-level and low-level modules depend on***
public interface EmailClient {
    void sendEmail(String recipient, String subject, String body);
}

/// ***Our specific email clients implement the above interface.***\
/// ***Each one knows how to talk to its own email provider, but they all share the same contract.***
class GmailClientImpl implements EmailClient {

    @Override
    public void sendEmail(String recipient, String subject, String body) {
        System.out.println("Connecting to Gmail SMTP server...");
        System.out.println("Sending email via Gmail to: " + recipient);
        System.out.println("Subject: " + subject);
        System.out.println("Body: " + body);

        // ...Actual Gmail API interaction logic...

        System.out.println("Gmail email sent successfully!");
    }
}

class OutlookClientImpl implements EmailClient {

    @Override
    public void sendEmail(String recipient, String subject, String body) {
        System.out.println("Connecting to Outlook Exchange server...");
        System.out.println("Sending email via Outlook to: " + recipient);
        System.out.println("Subject: " + subject);
        System.out.println("Body: " + body);

        // ...Actual Outlook API interaction logic...

        System.out.println("Outlook email sent successfully!");
    }
}

/// ***Now comes the key change.***\
/// ***Our EmailService will no longer know about GmailClientImpl or OutlookClientImpl.***\
/// ***It will only know about the EmailClient interface.***\
/// ***The actual implementation gets "injected" into it from the outside.***
class EmailService {

    private final EmailClient emailClient;  // Depends on the INTERFACE!

    // Dependency is "injected" via the constructor
    public EmailService(EmailClient emailClient) {
        this.emailClient = emailClient;
    }

    public void sendWelcomeEmail(String recipient, String userName) {
        String subject = "Welcome to our platform, " + userName + "!";
        String body = "Thanks for signing up to our awesome platform. We're glad to have you!";
        this.emailClient.sendEmail(recipient, subject, body); // Calls the interface method
    }

    public void sendPasswordResetEmail(String userEmail) {
        String subject = "Your Password Reset Request";
        String body = "Please click the link below to reset your password...";
        this.emailClient.sendEmail(userEmail, subject, body);
    }
}

class EmailClientDemo {

    static void main(String[] args) {

        System.out.println("--- Using Gmail ---");
        EmailService gmailService = new EmailService(new GmailClientImpl());
        gmailService.sendWelcomeEmail("user@example.com", "Alice");

        System.out.println("--- Using Outlook ---");
        EmailService outlookService = new EmailService(new OutlookClientImpl());
        outlookService.sendPasswordResetEmail("alice@example.com");
    }
}

/// ***Example of ClientService done badly. No flexibility for diverse into other email services***
//class GmailClient {
//    public void sendGmail(String toAddress, String subjectLine, String emailBody) {
//        System.out.println("Connecting to Gmail SMTP server...");
//        System.out.println("Sending email via Gmail to: " + toAddress);
//        System.out.println("Subject: " + subjectLine);
//        System.out.println("Body: " + emailBody);
//        // ... actual Gmail API interaction logic ...
//        System.out.println("Gmail email sent successfully!");
//    }
//}
//
//class EmailServicePrev {
//    private GmailClient gmailClient;
//
//    public EmailServicePrev() {
//        this.gmailClient = new GmailClient();
//    }
//
//    public void sendWelcomeEmail(String userEmail, String userName) {
//        String subject = "Welcome, " + userName + "!";
//        String body = "Thanks for signing up to our awesome platform. We're glad to have you!";
//        this.gmailClient.sendGmail(userEmail, subject, body);
//    }
//
//    public void sendPasswordResetEmail(String userEmail) {
//        String subject = "Reset Your Password";
//        String body = "Please click the link below to reset your password...";
//        this.gmailClient.sendGmail(userEmail, subject, body);
//    }
//}
