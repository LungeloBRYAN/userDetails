package userdetails;

import java.util.ArrayList;
import java.util.Random;
import java.util.regex.Pattern;
import java.io.FileWriter;
import java.io.IOException;


 
public class Message {

    // Variables that store one message's information
    private String messageID;
    private int    messageNumber;
    private String recipient;
    private String message;
    private String messageHash;
    private ArrayList<String> sentMessages = new ArrayList<String>();
    private int totalSent = 0;

    // This counter is shared so every message gets a unique number
    private static int counter = 0;

    // Constructor 1 - used when sending a new message (generates its own ID)
    public Message(String recipient, String message) {
        this.messageNumber = counter;
        counter++;
        this.recipient   = recipient;
        this.message     = message;
        this.messageID   = generateID();
        this.messageHash = createMessageHash();
    }

    // Constructor 2 - used in tests where we need a fixed, predictable ID
    public Message(String fixedID, String recipient, String message, int fixedNumber) {
        this.messageID     = fixedID;
        this.messageNumber = fixedNumber;
        this.recipient     = recipient;
        this.message       = message;
        this.messageHash   = createMessageHash();
    }

    // Generates a random 10-digit message ID
    private String generateID() {
        Random r = new Random();
        long id = 1000000000L + (long)(r.nextDouble() * 9000000000L);
        return String.valueOf(id);
    }

    // Method 1: Checks the message ID is 10 characters or less
    public boolean checkMessageID() {
        return messageID.length() <= 10;
    }

    // Returns a message confirming the ID that was generated
    public String checkMessageIDMessage() {
        return "Message ID generated: " + messageID;
    }

    // Method 2: Checks the recipient cell number format
    public String checkRecipientCell() {
        if (Pattern.matches("^\\+\\d{11}$", recipient)) {
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number is incorrectly formatted or does not contain " +
                   "an international code. Please correct the number and try again.";
        }
    }

    // Method 3: Creates the message hash from ID, number, first and last word
    public String createMessageHash() {
        String firstTwo  = messageID.substring(0, 2);
        String[] words   = message.trim().split("\\s+");
        String firstWord = words[0].replaceAll("[^a-zA-Z]", "").toUpperCase();
        String lastWord  = words[words.length - 1].replaceAll("[^a-zA-Z]", "").toUpperCase();
        return firstTwo + ":" + messageNumber + ":" + firstWord + lastWord;
    }

    // Method 4: Checks the message is 250 characters or less
    public String checkMessageLength() {
        if (message.length() <= 250) {
            return "Message ready to send.";
        } else {
            int over = message.length() - 250;
            return "Message exceeds 250 characters by " + over + "; please reduce the size.";
        }
    }

    // Method 5: Handles what happens when the user picks Send, Disregard or Store
    public String SentMessage(int choice) {
        if (choice == 1) {
            totalSent++;
            sentMessages.add("ID: " + messageID + " | Hash: " + messageHash
                           + " | To: " + recipient + " | Msg: " + message);
            return "Message successfully sent.";
        } else if (choice == 2) {
            return "Press 0 to delete the message.";
        } else if (choice == 3) {
            storeMessage();
            return "Message successfully stored.";
        }
        return "Invalid option.";
    }

    // Method 6: Returns all sent messages as a single string
    public String printMessages() {
        if (sentMessages.isEmpty()) {
            return "No messages sent yet.";
        }
        String result = "";
        for (int i = 0; i < sentMessages.size(); i++) {
            result = result + sentMessages.get(i) + "\n";
        }
        return result;
    }

    // Method 7: Returns the total number of messages sent
    public int returnTotalMessages() {
        return totalSent;
    }

    // Method 8: Saves the message to messages.json
    public void storeMessage() {
        String json = "{ \"messageID\": \""  + messageID   + "\", "
                    + "\"messageHash\": \"" + messageHash + "\", "
                    + "\"recipient\": \""   + recipient   + "\", "
                    + "\"message\": \""     + message     + "\" }";
        try {
            FileWriter fw = new FileWriter("messages.json", true);
            fw.write(json + "\n");
            fw.close();
            System.out.println("Message saved to messages.json");
        } catch (IOException e) {
            System.out.println("Error saving message: " + e.getMessage());
        }
    }

    //  Getters
    public String getMessageID()     { return messageID;     }
    public String getRecipient()     { return recipient;     }
    public String getMessage()       { return message;       }
    public String getMessageHash()   { return messageHash;   }
    public int    getMessageNumber() { return messageNumber; }
}
