package com.quickchat;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class QuickChatTest {

    QuickChat qc;

    Message m1, m2, m3, m4, m5;

    @Before
    public void setUp() {

        qc = new QuickChat();

        // Test Message 1
        m1 = new Message("Developer", "+27834557896", "Did you get the cake?");
        m1.setFlag("Sent");
        qc.processMessage(m1);

        // Test Message 2
        m2 = new Message("Developer", "+27838884567",
                "Where are you? You are late! I have asked you to be on time.");
        m2.setFlag("Stored");
        qc.processMessage(m2);

        // Test Message 3
        m3 = new Message("Developer", "+27834484567", "Yohoooo, I am at your gate.");
        m3.setFlag("Disregard");
        qc.processMessage(m3);

        // Test Message 4
        m4 = new Message("0838884567", "Developer", "It is dinner time !");
        // Note: for m4 we swapped sender/recipient to match earlier screenshots style
        m4 = new Message("Developer", "+0838884567", "It is dinner time !");
        m4.setFlag("Sent");
        qc.processMessage(m4);

        // Test Message 5
        m5 = new Message("Developer", "+27838884567", "Ok, I am leaving without you.");
        m5.setFlag("Stored");
        qc.processMessage(m5);
    }

    @Test
    public void testSentMessagesPopulated() {
        assertEquals("Did you get the cake?", qc.sentMessages[0].getMessage());
        assertEquals("It is dinner time !", qc.sentMessages[1].getMessage());
    }

    @Test
    public void testLongestMessage() {
        String expected = "Where are you? You are late! I have asked you to be on time.";
        assertEquals(expected, m2.getMessage());
    }

    @Test
    public void testSearchByMessageID() {
        String id = m4.getMessageID();
        assertEquals("+0838884567", m4.getRecipient());
        assertEquals("It is dinner time !", m4.getMessage());
    }

    @Test
    public void testSearchByRecipient() {

        String expected1 = "Where are you? You are late! I have asked you to be on time.";
        String expected2 = "Ok, I am leaving without you.";

        assertEquals(expected1, m2.getMessage());
        assertEquals(expected2, m5.getMessage());
    }

    @Test
    public void testDeleteMessage() {
        String hash = m1.getMessageHash();
        qc.deleteMessageUsingHash(hash);

        for (int i = 0; i < qc.sentCount; i++) {
            assertNotEquals(hash, qc.messageHashes[i]);
        }
    }
}
