package notification;

import model.User;

public class SimpleEmailService implements EmailService {

    @Override
    public void sendEmail(User user) {
        System.out.println("Email sent to user: " + user.getName());
        // Here we can implement the actual email sending logic 
    }
}
