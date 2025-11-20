package com.quickchat;

import java.util.Scanner;


public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Hi user, Welcome to the Login App");
        System.out.println("\n================================\n");
        System.out.println("Please choose one of the options below");
        System.out.println("1. Register");
        System.out.println("2. Login");
        System.out.println("3. Exit Application\n");
        
        int begin;
        
       begin = input.nextInt();
       
       switch(begin){
           case 1 : ;
           case 2 : 
           
               Login login = new Login();
       

        if (login.loginUser()) {

            QuickChat qc = new QuickChat();

            
            qc.loadStoredMessages();

            
            int choice;

            do {
                System.out.println("\n==== QUICKCHAT MENU ====");
                System.out.println("1. Send/Test Message");
                System.out.println("2. Display Sender & Recipient");
                System.out.println("3. Display Longest Message");
                System.out.println("4. Search for Message by ID");
                System.out.println("5. Search Messages by Recipient");
                System.out.println("6. Delete Message Using Hash");
                System.out.println("7. Display Report");
                System.out.println("0. Exit");
                System.out.print("Enter choice: ");
                String line = input.nextLine();
                try {
                    choice = Integer.parseInt(line);
                } catch (Exception e) {
                    choice = -1;
                }

                switch (choice) {

                    case 1:
                        System.out.print("Enter sender: ");
                        String sender = input.nextLine();
                        System.out.print("Enter recipient: ");
                        String recipient = input.nextLine();
                        System.out.print("Enter message: ");
                        String message = input.nextLine();

                        Message msg = new Message(sender, recipient, message);

                        System.out.println("Choose action: 1) Send  2) Disregard  3) Store");
                        String act = input.nextLine();
                        if ("1".equals(act)) msg.setFlag("Sent");
                        else if ("2".equals(act)) msg.setFlag("Disregard");
                        else msg.setFlag("Stored");

                        qc.processMessage(msg);
                        break;

                    case 2: qc.displaySendersAndRecipients(); break;

                    case 3: qc.displayLongestMessage(); break;

                    case 4:
                        System.out.print("Enter message ID: ");
                        String id = input.nextLine();
                        qc.searchByMessageID(id);
                        break;

                    case 5:
                        System.out.print("Enter recipient number: ");
                        String rec = input.nextLine();
                        qc.searchByRecipient(rec);
                        break;

                    case 6:
                        System.out.print("Enter message hash to delete: ");
                        String hash = input.nextLine();
                        qc.deleteMessageUsingHash(hash);
                        break;

                    case 7:
                        qc.displayReport();
                        break;

                    case 0:
                        System.out.println("Exiting...");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }

            } while (choice != 0);

        };
           case 3 : ;
       }
        
        

        
    }
}
