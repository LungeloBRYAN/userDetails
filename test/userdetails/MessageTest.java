package userdetails;

import org.junit.Test;
import static org.junit.Assert.*;

public class MessageTest {

    Message msg1 = new Message("0012345678", "+27718693002",
                               "Hi Mike, can you join us for dinner tonight?", 0);

    Message msg2 = new Message("0098765432", "08575975889",
                               "Hi Keegan, did you receive the payment?", 1);

    // Test 1
    @Test
    public void testMessageReadyToSend() {
        assertEquals("Message ready to send.", msg1.checkMessageLength());
    }

    // Test 2
    @Test
    public void testMessageTooLong() {
        String longText = "";
        for (int i = 0; i < 260; i++) {
            longText = longText + "A";
        }
        Message longMsg = new Message("1234567890", "+27718693002", longText, 2);
        assertEquals("Message exceeds 250 characters by 10; please reduce the size.",
                     longMsg.checkMessageLength());
    }

    // Test 3
    @Test
    public void testRecipientCorrect() {
        assertEquals("Cell phone number successfully captured.",
                     msg1.checkRecipientCell());
    }

    // Test 4
    @Test
    public void testRecipientIncorrect() {
        assertEquals("Cell phone number is incorrectly formatted or does not contain " +
                     "an international code. Please correct the number and try again.",
                     msg2.checkRecipientCell());
    }

    // Test 5
    @Test
    public void testMessageHash() {
        assertEquals("00:0:HITONIGHT", msg1.getMessageHash());
    }

    // Test 6
    @Test
    public void testMessageHashesInLoop() {
        Message[] msgs     = {msg1, msg2};
        String[]  expected = {"00:0:HITONIGHT", "00:1:HIPAYMENT"};
        for (int i = 0; i < msgs.length; i++) {
            assertEquals(expected[i], msgs[i].getMessageHash());
        }
    }

    // Test 7
    @Test
    public void testMessageIDGenerated() {
        assertEquals("Message ID generated: 0012345678",
                     msg1.checkMessageIDMessage());
    }

    // Test 8
    @Test
    public void testSendMessage() {
        assertEquals("Message successfully sent.", msg1.SentMessage(1));
    }

    // Test 9
    @Test
    public void testDisregardMessage() {
        assertEquals("Press 0 to delete the message.", msg1.SentMessage(2));
    }

    // Test 10
    @Test
    public void testStoreMessage() {
        assertEquals("Message successfully stored.", msg1.SentMessage(3));
    }

    // Test 11
    @Test
    public void testMessageIDTrue() {
        assertTrue(msg1.checkMessageID());
    }

    // Test 12
    @Test
    public void testMessageIDFalse() {
        Message badMsg = new Message("12345678901", "+27718693002", "Hello there", 3);
        assertFalse(badMsg.checkMessageID());
    }

    // Test 13
    @Test
    public void testPrintMessages() {
        msg1.SentMessage(1);
        assertTrue(msg1.printMessages().contains("+27718693002"));
    }
}
