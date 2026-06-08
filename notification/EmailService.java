package notification;

import model.User;

public interface EmailService {
    void sendEmail(User user);
}
