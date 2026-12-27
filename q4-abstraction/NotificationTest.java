// Name: Charles Akuffo | Student ID: 22460763 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "Lectures start Monday."));
        service.add(new SmsNotification("0209876543", "Exam notice. ".repeat(15)));
        service.add(new EmailNotification("student@st.ug.edu.gh", "Your results are now available on the portal."));
        service.add(new EmailNotification("student.ug.edu.gh", "This one has no @ sign."));
        service.add(new PushNotification("tok_abc12345", "Class cancelled today."));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        service.scheduleAll("2027-01-11 08:00");
    }
}
