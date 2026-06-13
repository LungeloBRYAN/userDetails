package userdetails;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

// Unit tests for Part 3 array features.
// Test data matches the assignment specification exactly.
public class TaskTest {

    // Same parallel arrays as logIN.java
    String[] sentMessages        = new String[100];
    String[] sentMessageHashes   = new String[100];
    String[] sentMessageIDs      = new String[100];
    int sentCount                = 0;

    String[] disregardedMessages = new String[100];
    int disregardedCount         = 0;

    String[] storedMessages      = new String[100];
    String[] storedRecipients    = new String[100];
    String[] storedMessageHashes = new String[100];
    String[] storedMessageIDs    = new String[100];
    int storedCount              = 0;

    // Reset arrays and populate before each test
    @Before
    public void setUp() {
        sentCount        = 0;
        disregardedCount = 0;
        storedCount      = 0;

        // Fixed ID messages so hashes are predictable
        Message msg1 = new Message("1111111111", "+27834557896", "Did you get the cake?",                                        1);
        Message msg2 = new Message("2222222222", "+27838884567", "Where are you? You are late! I have asked you to be on time.", 2);
        Message msg3 = new Message("3333333333", "+27834484567", "Yohoooo, I am at your gate.",                                  3);
        Message msg4 = new Message("0838884567", "0838884567",   "It is dinner time !",                                          4);
        Message msg5 = new Message("5555555555", "+27838884567", "Ok, I am leaving without you.",                                5);

        addMessage(msg1, 1);
        addMessage(msg2, 3);
        addMessage(msg3, 2);
        addMessage(msg4, 1);
        addMessage(msg5, 3);
    }

    private void addMessage(Message msg, int choice) {
        if (choice == 1) {
            sentMessages[sentCount]      = msg.getMessage();
            sentMessageHashes[sentCount] = msg.getMessageHash();
            sentMessageIDs[sentCount]    = msg.getMessageID();
            sentCount++;
        } else if (choice == 2) {
            disregardedMessages[disregardedCount] = msg.getMessage();
            disregardedCount++;
        } else if (choice == 3) {
            storedMessages[storedCount]      = msg.getMessage();
            storedRecipients[storedCount]    = msg.getRecipient();
            storedMessageHashes[storedCount] = msg.getMessageHash();
            storedMessageIDs[storedCount]    = msg.getMessageID();
            storedCount++;
        }
    }

    // Test 1: Sent Messages array correctly populated
    // Expected: "Did you get the cake?" and "It is dinner time !"
    @Test
    public void testSentMessagesCorrectlyPopulated() {
        assertEquals(2, sentCount);
        assertEquals("Did you get the cake?", sentMessages[0]);
        assertEquals("It is dinner time !", sentMessages[1]);
    }

    // Test 2: Display the longest stored message
    // Expected: "Where are you? You are late! I have asked you to be on time."
    @Test
    public void testDisplayLongestMessage() {
        String longest = storedMessages[0];
        for (int i = 1; i < storedCount; i++) {
            if (storedMessages[i].length() > longest.length()) {
                longest = storedMessages[i];
            }
        }
        assertEquals("Where are you? You are late! I have asked you to be on time.", longest);
    }

    // Test 3: Search for message ID "0838884567"
    // Expected: "It is dinner time !"
    @Test
    public void testSearchByMessageID() {
        String found = "";
        for (int i = 0; i < sentCount; i++) {
            if (sentMessageIDs[i].equals("0838884567")) {
                found = sentMessages[i];
                break;
            }
        }
        assertEquals("It is dinner time !", found);
    }

    // Test 4: Search all messages for recipient +27838884567
    // Expected: both messages for that recipient
    @Test
    public void testSearchByRecipient() {
        String[] results = new String[100];
        int resultsCount = 0;
        for (int i = 0; i < storedCount; i++) {
            if (storedRecipients[i].equals("+27838884567")) {
                results[resultsCount] = storedMessages[i];
                resultsCount++;
            }
        }
        assertEquals(2, resultsCount);
        assertEquals("Where are you? You are late! I have asked you to be on time.", results[0]);
        assertEquals("Ok, I am leaving without you.", results[1]);
    }

    // Test 5: Delete message using hash of msg2
    // Expected: message confirmed deleted and storedCount reduced to 1
    @Test
    public void testDeleteByHash() {
        String hashToDelete = storedMessageHashes[0];
        String deleted = "";
        for (int i = 0; i < storedCount; i++) {
            if (storedMessageHashes[i].equals(hashToDelete)) {
                deleted = storedMessages[i];
                for (int j = i; j < storedCount - 1; j++) {
                    storedMessages[j]      = storedMessages[j + 1];
                    storedRecipients[j]    = storedRecipients[j + 1];
                    storedMessageHashes[j] = storedMessageHashes[j + 1];
                    storedMessageIDs[j]    = storedMessageIDs[j + 1];
                }
                storedCount--;
                break;
            }
        }
        assertEquals("Where are you? You are late! I have asked you to be on time.", deleted);
        assertEquals(1, storedCount);
    }

    // Test 6: Display report - stored arrays all populated at matching indexes
    // Expected: 2 stored messages with hash, recipient and message at each index
    @Test
    public void testDisplayReport() {
        assertEquals(2, storedCount);
        assertEquals("+27838884567", storedRecipients[0]);
        assertEquals("Where are you? You are late! I have asked you to be on time.", storedMessages[0]);
        assertFalse(storedMessageHashes[0].isEmpty());
    }
}
