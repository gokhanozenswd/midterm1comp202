package q3;
//TODO: Remove direct dependency on SMSService
//Depend on NotificationService abstraction
//Use constructor injection
public class AppointmentManager {
    private SMSService smsService = new SMSService() {
        @Override
        public void send(String message) {

        }
    };

    public void notifyPatient(String message) {
        smsService.sendSMS(message);
    }
}

