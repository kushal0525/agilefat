package com.example;

import org.junit.Test;
import static org.junit.Assert.*;

public class VoterTest {

    @Test
    public void testEligibleVoter() {
        Voter v = new Voter("Ravi", 25, "Indian", "V101", true);
        String result = v.checkEligibility();
        assertEquals("Ravi is eligible to vote", result);
    }

    @Test
    public void testUnderageVoter() {
        Voter v = new Voter("John", 16, "Indian", "V102", true);
        String result = v.checkEligibility();
        assertTrue(result.contains("Underage"));
    }

    @Test
    public void testNonCitizen() {
        Voter v = new Voter("Ali", 30, "Pakistani", "V103", true);
        String result = v.checkEligibility();
        assertTrue(result.contains("Not a citizen"));
    }

    @Test
    public void testInvalidId() {
        Voter v = new Voter("Satwik", 22, "Indian", "V104", false);
        String result = v.checkEligibility();
        assertTrue(result.contains("Invalid ID"));
    }
}