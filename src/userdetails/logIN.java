package userdetails;

import java.util.Scanner;
import java.io.BufferedReader;
import java.io.FileReader;

public class logIN {

    public static void main(String[] args) {

        Scanner enter = new Scanner(System.in);
        UserDetails user = new UserDetails("", "", "");
        int totalSent = 0;

        // Part 3 - parallel arrays (max 100 messages each)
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

        //STEP 1: Get the user's name
        System.out.print("Enter First Name: ");
        String firstName = enter.nextLine();
        user.setFirstName(firstName);

        System.out.print("Enter Last Name: ");
        String lastName = enter.nextLine();
        user.setLastName(lastName);

        // STEP 2: Register
        String regResult = "";
        while (!regResult.equals("User successfully registered.")) {
            System.out.print("Enter Username (max 5 chars, must include _): ");
            String username = enter.nextLine();

            System.out.print("Enter Password: ");
            String password = enter.nextLine();

            System.out.print("Enter Phone Number (+27...): ");
            String phone = enter.nextLine();

            regResult = user.registerUser(username, password, phone);
            System.out.println(regResult);
        }

        // STEP 3: Login
        boolean loggedIn = false;
        while (!loggedIn) {
            System.out.print("Enter Username: ");
            String loginUser = enter.nextLine();

            System.out.print("Enter Password: ");
            String loginPass = enter.nextLine();

            loggedIn = user.loginUser(loginUser, loginPass);
            System.out.println(user.returnLoginStatus(loggedIn));
        }

        //STEP 4 Welcome screen
        System.out.println("Welcome to QuickChat.");

        System.out.print("How many messages do you want to send? ");
        int numMessages = Integer.parseInt(enter.nextLine());

        
        // Reference: https://www.w3schools.com/java/java_files_read.asp
        try {
            BufferedReader reader = new BufferedReader(new FileReader("messages.json"));
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                String id        = getJsonValue(line, "messageID");
                String hash      = getJsonValue(line, "messageHash");
                String recipient = getJsonValue(line, "recipient");
                String message   = getJsonValue(line, "message");
                if (!message.isEmpty() && !recipient.isEmpty()) {
                    storedMessages[storedCount]      = message;
                    storedRecipients[storedCount]    = recipient;
                    storedMessageHashes[storedCount] = hash;
                    storedMessageIDs[storedCount]    = id;
                    storedCount++;
                }
            }
            reader.close();
        } catch (Exception e) {
            // no file yet, arrays stay empty
        }

        // STEP 5: Menu
        int menuChoice = 0;

        while (menuChoice != 4) {

            System.out.println("\n1) Send Messages");
            System.out.println("2) Show recently sent messages");
            System.out.println("3) Stored Messages");
            System.out.println("4) Quit");
            System.out.print("Choose: ");
            menuChoice = Integer.parseInt(enter.nextLine());

            // Option 1 Send Messages
            if (menuChoice == 1) {

                int i = 0;
                while (i < numMessages) {
                    System.out.println("\n-- Message " + (i + 1) + " of " + numMessages + " --");

                    System.out.print("Recipient number (+27...): ");
                    String recipient = enter.nextLine();

                    System.out.print("Type your message: ");
                    String text = enter.nextLine();

                    Message msg = new Message(recipient, text);

                    String lengthResult = msg.checkMessageLength();
                    System.out.println(lengthResult);

                    if (!lengthResult.equals("Message ready to send.")) {
                        System.out.println("Please shorten your message and try again.");
                    } else {
                        System.out.println("1) Send Message");
                        System.out.println("2) Disregard Message");
                        System.out.println("3) Store Message to send later");
                        System.out.print("Choose: ");
                        int sendChoice = Integer.parseInt(enter.nextLine());

                        String sendResult = msg.SentMessage(sendChoice);
                        System.out.println(sendResult);

                        //Part 3 add to the correct parallel array
                        if (sendChoice == 1) {
                            totalSent++;
                            sentMessages[sentCount]      = msg.getMessage();
                            sentMessageHashes[sentCount] = msg.getMessageHash();
                            sentMessageIDs[sentCount]    = msg.getMessageID();
                            sentCount++;
                        } else if (sendChoice == 2) {
                            disregardedMessages[disregardedCount] = msg.getMessage();
                            disregardedCount++;
                        } else if (sendChoice == 3) {
                            storedMessages[storedCount]      = msg.getMessage();
                            storedRecipients[storedCount]    = msg.getRecipient();
                            storedMessageHashes[storedCount] = msg.getMessageHash();
                            storedMessageIDs[storedCount]    = msg.getMessageID();
                            storedCount++;
                        }

                        System.out.println("Message ID:   " + msg.getMessageID());
                        System.out.println("Message Hash: " + msg.getMessageHash());
                        System.out.println("Recipient:    " + msg.getRecipient());
                        System.out.println("Message:      " + msg.getMessage());

                        i++;
                    }
                }

                System.out.println("\nTotal messages sent: " + totalSent);

            // Option 2:Show recently sent messages
            } else if (menuChoice == 2) {

                if (sentCount == 0) {
                    System.out.println("No sent messages yet.");
                } else {
                    for (int s = 0; s < sentCount; s++) {
                        System.out.println(sentMessages[s]);
                    }
                }

            //Option 3 Stored Messages sub menu
            } else if (menuChoice == 3) {

                String subChoice = "";

                while (!subChoice.equals("7")) {
                    System.out.println("\na) Display all stored messages");
                    System.out.println("b) Display the longest stored message");
                    System.out.println("c) Search for a message ID");
                    System.out.println("d) Search by recipient");
                    System.out.println("e) Delete a message using message hash");
                    System.out.println("f) Display message report");
                    System.out.println("7) Back");
                    System.out.print("Choose: ");
                    subChoice = enter.nextLine().trim();

                    // a)Display sender and recipient of all stored messages
                    if (subChoice.equals("a")) {
                        if (storedCount == 0) {
                            System.out.println("No stored messages.");
                        } else {
                            for (int i = 0; i < storedCount; i++) {
                                System.out.println("Recipient: " + storedRecipients[i]);
                                System.out.println("Message:   " + storedMessages[i]);
                            }
                        }

                    // b)Display the longest stored message
                    } else if (subChoice.equals("b")) {
                        if (storedCount == 0) {
                            System.out.println("No stored messages.");
                        } else {
                            String longest = storedMessages[0];
                            for (int i = 1; i < storedCount; i++) {
                                if (storedMessages[i].length() > longest.length()) {
                                    longest = storedMessages[i];
                                }
                            }
                            System.out.println("Longest message: " + longest);
                        }

                    // c)Search by message ID, display recipient and message
                    } else if (subChoice.equals("c")) {
                        System.out.print("Enter message ID: ");
                        String searchID = enter.nextLine();
                        boolean found = false;
                        for (int i = 0; i < storedCount; i++) {
                            if (storedMessageIDs[i].equals(searchID)) {
                                System.out.println("Recipient: " + storedRecipients[i]);
                                System.out.println("Message:   " + storedMessages[i]);
                                found = true;
                                break;
                            }
                        }
                        if (!found) {
                            for (int i = 0; i < sentCount; i++) {
                                if (sentMessageIDs[i].equals(searchID)) {
                                    System.out.println("Message: " + sentMessages[i]);
                                    found = true;
                                    break;
                                }
                            }
                        }
                        if (!found) System.out.println("Message ID not found.");

                    // d)Search all messages for a particular recipient
                    } else if (subChoice.equals("d")) {
                        System.out.print("Enter recipient: ");
                        String searchRecipient = enter.nextLine();
                        boolean found = false;
                        for (int i = 0; i < storedCount; i++) {
                            if (storedRecipients[i].equals(searchRecipient)) {
                                System.out.println(storedMessages[i]);
                                found = true;
                            }
                        }
                        if (!found) System.out.println("No messages found for: " + searchRecipient);

                    // e)Delete a message using the message hash
                    } else if (subChoice.equals("e")) {
                        System.out.print("Enter message hash: ");
                        String searchHash = enter.nextLine();
                        boolean found = false;
                        for (int i = 0; i < storedCount; i++) {
                            if (storedMessageHashes[i].equals(searchHash)) {
                                System.out.println("Message: \"" + storedMessages[i] + "\" successfully deleted.");
                                // shift remaining elements left to fill the gap
                                for (int j = i; j < storedCount - 1; j++) {
                                    storedMessages[j]      = storedMessages[j + 1];
                                    storedRecipients[j]    = storedRecipients[j + 1];
                                    storedMessageHashes[j] = storedMessageHashes[j + 1];
                                    storedMessageIDs[j]    = storedMessageIDs[j + 1];
                                }
                                storedCount--;
                                found = true;
                                break;
                            }
                        }
                        if (!found) System.out.println("Hash not found.");

                    // f)Display report: hash, recipient, message
                    } else if (subChoice.equals("f")) {
                        if (storedCount == 0) {
                            System.out.println("No stored messages.");
                        } else {
                            for (int i = 0; i < storedCount; i++) {
                                System.out.println("Message Hash: " + storedMessageHashes[i]);
                                System.out.println("Recipient:    " + storedRecipients[i]);
                                System.out.println("Message:      " + storedMessages[i]);
                            }
                        }
                    }
                }

            } else if (menuChoice == 4) {
                System.out.println("Goodbye!");
            }
        }

        enter.close();
    }

    //Extracts a value from a JSON line e.g. "recipient": "+27123456789"
    private static String getJsonValue(String line, String key) {
        String search = "\"" + key + "\": \"";
        int start = line.indexOf(search);
        if (start == -1) return "";
        start = start + search.length();
        int end = line.indexOf("\"", start);
        if (end == -1) return "";
        return line.substring(start, end);
    }
}
