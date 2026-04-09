package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AppTest {

    @Test
    void testJavaVersion() {
        String version = System.getProperty("java.version");
        assertNotNull(version);
        assertTrue(version.startsWith("17") || Integer.parseInt(version.split("\\.")[0]) >= 17,
            "Expected Java 17+, got: " + version);
    }
}
