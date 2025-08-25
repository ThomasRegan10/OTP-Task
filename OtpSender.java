import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import java.util.Random;
import java.util.Scanner;

public class OtpSender {

    public static final String ACCOUNT_SID = "AC7029206ffe480e20b68caf8a3a649e519";
    public static final String AUTH_TOKEN = "7c5aa7896f38a7c572025602fe41857";

    public static final String FROM_NUMBER = "+18148852592";  // Twilio number
    public static final String TO_NUMBER = "+919904264869";   // Verified number

    public static void main(String[] args) {

        Twilio.init(ACCOUNT_SID, AUTH_TOKEN);

        // Generate 6-digit OTP
        Random random = new Random();
        int otp = 100000 + random.nextInt(900000);

        try {
            // Send OTP via SMS
            Message message = Message.creator(
                    new PhoneNumber(TO_NUMBER),
                    new PhoneNumber(FROM_NUMBER),
                    "Your OTP is: " + otp
            ).create();

            System.out.println("OTP Sent Successfully! SID: " + message.getSid());

            // Ask user to enter OTP
            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter the OTP you received: ");
            int enteredOtp = scanner.nextInt();

            // Verify OTP
            if (enteredOtp == otp) {
                System.out.println("✅ OTP is matched!");
            } else {
                System.out.println("❌ OTP is incorrect!");
            }

            scanner.close();

        } catch (Exception e) {
            System.out.println("Error sending OTP: " + e.getMessage());
        }
    }
}
