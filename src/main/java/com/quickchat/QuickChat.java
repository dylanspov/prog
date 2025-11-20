package com.quickchat;

import java.util.*;
import java.io.*;
import org.json.simple.*;
import org.json.simple.parser.JSONParser;

public class QuickChat {

    public static Message[] sentMessages = new Message[50];
    public static Message[] disregardedMessages = new Message[50];
    public static Message[] storedMessages = new Message[50];

    public static String[] messageHashes = new String[50];
    public static String[] messageIDs = new String[50];

    public static int sentCount = 0;
    public static int disregardedCount = 0;
    public static int storedCount = 0;

    Scanner input = new Scanner(System.in);

    public QuickChat() {
    }

    public void loadStoredMessages() {
        try {
            InputStream is = getClass().getClassLoader().getResourceAsStream("stored_messages.json");
            if (is == null) {
                System.out.println("No stored_messages.json found in resources.");
                return;
            }
            JSONParser parser = new JSONParser();
            JSONArray array = (JSONArray) parser.parse(new InputStreamReader(is, "UTF-8"));

            for (Object obj : array) {
                JSONObject jsonObj = (JSONObject) obj;

                String sender = (String) jsonObj.get("sender");
                String recipient = (String) jsonObj.get("recipient");
                String message = (String) jsonObj.get("message");
                String flag = (String) jsonObj.get("flag");

                Message loaded = new Message(sender, recipient, message);
                loaded.setFlag(flag);

                storedMessages[storedCount] = loaded;
                storedCount++;
            }

            System.out.println("Loaded " + storedCount + " stored messages from JSON.");
        } catch (Exception e) {
            System.out.println("Error loading stored messages: " + e.getMessage());
        }
    }

    public void processMessage(Message msg) {

        String f = msg.getFlag();
        if (f == null) f = "";
        if (f.equalsIgnoreCase("Sent")) {
            sentMessages[sentCount] = msg;
            messageHashes[sentCount] = msg.getMessageHash();
            messageIDs[sentCount] = msg.getMessageID();
            sentCount++;
        } else if (f.equalsIgnoreCase("Disregard")) {
            disregardedMessages[disregardedCount] = msg;
            disregardedCount++;
        } else if (f.equalsIgnoreCase("Stored")) {
            storedMessages[storedCount] = msg;
            storedCount++;
        }
    }

    public void displaySendersAndRecipients() {
        System.out.println("==== SENT MESSAGES ====");
        for (int i = 0; i < sentCount; i++) {
            System.out.println("Sender: " + sentMessages[i].getSender());
            System.out.println("Recipient: " + sentMessages[i].getRecipient());
            System.out.println("Message: " + sentMessages[i].getMessage());
            System.out.println("------------------------");
        }
    }

    public void displayLongestMessage() {
        Message longest = null;

        for (int i = 0; i < sentCount; i++) {
            if (longest == null || sentMessages[i].getMessage().length() > longest.getMessage().length()) {
                longest = sentMessages[i];
            }
        }

        if (longest != null) {
            System.out.println("Longest Message:");
            System.out.println(longest.getMessage());
        } else {
            System.out.println("No sent messages yet.");
        }
    }

    public void searchByMessageID(String id) {
        for (int i = 0; i < sentCount; i++) {
            if (messageIDs[i].equals(id)) {
                System.out.println("Recipient: " + sentMessages[i].getRecipient());
                System.out.println("Message: " + sentMessages[i].getMessage());
                return;
            }
        }
        System.out.println("Message ID not found.");
    }

    public void searchByRecipient(String recipient) {
        System.out.println("Messages for " + recipient + ":");
        boolean found=false;
        for (int i = 0; i < sentCount; i++) {
            if (sentMessages[i].getRecipient().equals(recipient)) {
                System.out.println(sentMessages[i].getMessage());
                found=true;
            }
        }
        if(!found) System.out.println("No messages for recipient.");
    }

    public void deleteMessageUsingHash(String hash) {

        for (int i = 0; i < sentCount; i++) {
            if (messageHashes[i].equals(hash)) {

                System.out.println("Message '" + sentMessages[i].getMessage() + "' successfully deleted.");

                for (int x = i; x < sentCount - 1; x++) {
                    sentMessages[x] = sentMessages[x + 1];
                    messageHashes[x] = messageHashes[x + 1];
                    messageIDs[x] = messageIDs[x + 1];
                }
                sentMessages[sentCount-1]=null;
                messageHashes[sentCount-1]=null;
                messageIDs[sentCount-1]=null;
                sentCount--;
                return;
            }
        }

        System.out.println("Hash not found.");
    }

    public void displayReport() {

        System.out.println("======= SENT MESSAGE REPORT =======");

        for (int i = 0; i < sentCount; i++) {
            System.out.println("Message Hash: " + messageHashes[i]);
            System.out.println("Recipient: " + sentMessages[i].getRecipient());
            System.out.println("Message: " + sentMessages[i].getMessage());
            System.out.println("-----------------------------------");
        }
    }
}
