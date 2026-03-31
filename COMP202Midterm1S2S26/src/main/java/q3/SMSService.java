package q3;
//TODO: Implement the NotificationService interface
//Adapt existing method accordingly
public abstract class SMSService implements NotificationService {

    public void sendSMS(String message) {
        System.out.println("Sending SMS: " + message);
    }
}

