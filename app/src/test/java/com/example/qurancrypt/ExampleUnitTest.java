package com.example.qurancrypt;

import org.junit.Test;

import static org.junit.Assert.*;

public class ExampleUnitTest {

    //verifies the SHA-512 hashing function successfully generates a hash output and that the hash length is correct
    @Test
    public void testHasherReturnsHash() throws Exception {
        String hash = Hasher.hash("101010"); //generate hash from sample binary input
        assertNotNull(hash); //ensure hash was generated
        assertEquals(128, hash.length()); //hash should contain 128 hexadecimal characters
    }

    //confirms that identical binary inputs always generate the same hash value
    @Test
    public void testSameInputGivesSameHash() throws Exception {
        String hash1 = Hasher.hash("101010"); //generate first hash
        String hash2 = Hasher.hash("101010"); //generate second hash using same input
        assertEquals(hash1, hash2); //hashes should be identical
    }

    //verifies that different binary inputs produce different hash outputs
    @Test
    public void testDifferentInputGivesDifferentHash() throws Exception {
        String hash1 = Hasher.hash("101010"); //generate first hash
        String hash2 = Hasher.hash("111000"); //generate hash from different input
        assertNotEquals(hash1, hash2); //hashes should not match
    }

    //checks whether the preprocessing module correctly detects and rejects empty input before verification continues
    @Test
    public void testEmptyInputThrowsError() {
        try {
            InputProcessor.process(null, ""); //attempt to process empty input
            fail("Expected exception was not thrown"); //test fails if no exception occurs
        } catch (Exception e) {
            assertEquals("Input is empty", e.getMessage()); //verify correct error message is returned
        }
    }
}