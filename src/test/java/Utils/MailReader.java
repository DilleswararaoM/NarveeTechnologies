//package Utils;
//
//import java.io.IOException;
//import java.util.Properties;
//import java.util.regex.Matcher;
//import java.util.regex.Pattern;
//
//import jakarta.mail.Folder;
//import jakarta.mail.Message;
//import jakarta.mail.MessagingException;
//import jakarta.mail.Session;
//import jakarta.mail.Store;
//import jakarta.mail.internet.MimeMultipart;
//import jakarta.mail.search.SubjectTerm;
//
//public class MailReader {
//
//	private static final String HOST = "imap.gmail.com";
//    private static final String PORT = "993";
//    public static String getOtpFromEmail(String username, String password, String emailSubject) throws Exception {
//        Properties props = new Properties();
//        props.put("mail.store.protocol", "imaps");
//        props.put("mail.imaps.host", HOST);
//        props.put("mail.imaps.port", PORT);
//        props.put("mail.imaps.ssl.trust", HOST);
//
//        Session session = Session.getDefaultInstance(props);
//        Store store = null;
//        Folder inbox = null;
//        String otp = null;
//
//        try {
//            // 1. Connect to the store (mail server)
//            store = session.getStore("imaps");
//            store.connect(HOST, username, password);
//
//            // 2. Open the INBOX folder
//            inbox = store.getFolder("INBOX");
//            inbox.open(Folder.READ_ONLY);
//
//            // 3. Search for the latest email with the specific subject
//            // Get messages received since the last time the test ran, or the last 10 messages
//            Message[] messages = inbox.search(new SubjectTerm(emailSubject));
//            
//            if (messages.length == 0) {
//                throw new MessagingException("No email found with the subject: " + emailSubject);
//            }
//
//            // Get the LAST message (most recent one)
//            Message latestMessage = messages[messages.length - 1];
//            
//            // 4. Extract content and find the OTP
//            otp = extractOtpFromMessage(latestMessage);
//
//        } finally {
//            // 5. Cleanup resources
//            if (inbox != null) inbox.close();
//            if (store != null) store.close();
//        }
//
//        if (otp == null) {
//            throw new Exception("OTP could not be extracted from the email body.");
//        }
//        return otp;
//    }
//	private static String extractOtpFromMessage(Message message) throws IOException, MessagingException {
//		// TODO Auto-generated method stub
//		Object content = message.getContent();
//        String text;
//
//        if (content instanceof String) {
//            text = (String) content;
//        } else if (content instanceof MimeMultipart) {
//            // Handle multipart content (common for HTML/Plain text emails)
//            MimeMultipart multiPart = (MimeMultipart) content;
//            text = multiPart.getBodyPart(0).getContent().toString();
//        } else {
//             // Fallback for other content types
//             text = message.getContent().toString();
//        }
//
//        // Regex to find a 4- to 6-digit number (common OTP length)
//        // You may need to customize this regex based on your email format!
//        Pattern pattern = Pattern.compile("(\\d{4,6})"); 
//        Matcher matcher = pattern.matcher(text);
//
//        if (matcher.find()) {
//            return matcher.group(1); // Return the captured group (the OTP)
//        }
//        return null;
//	}
//}
