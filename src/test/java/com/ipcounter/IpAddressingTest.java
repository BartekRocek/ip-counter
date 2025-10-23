package com.ipcounter;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for IpAddressing class.
 */
public class IpAddressingTest {

    @Test
    public void testBasicIpCounting() {
        assertEquals(50, IpAddressing.ipsBetween("10.0.0.0", "10.0.0.50"));
        assertEquals(256, IpAddressing.ipsBetween("10.0.0.0", "10.0.1.0"));
        assertEquals(246, IpAddressing.ipsBetween("20.0.0.10", "20.0.1.0"));
    }

    @Test
    public void testSameIpAddress() {
        assertEquals(0, IpAddressing.ipsBetween("10.0.0.1", "10.0.0.1"));
        assertEquals(0, IpAddressing.ipsBetween("192.168.1.1", "192.168.1.1"));
    }

    @Test
    public void testLargeRange() {
        // Test entire class C network
        assertEquals(256, IpAddressing.ipsBetween("192.168.0.0", "192.168.1.0"));

        // Test entire class B network
        assertEquals(65536, IpAddressing.ipsBetween("172.16.0.0", "172.17.0.0"));
    }

    @Test
    public void testConsecutiveIps() {
        assertEquals(1, IpAddressing.ipsBetween("10.0.0.0", "10.0.0.1"));
        assertEquals(1, IpAddressing.ipsBetween("192.168.1.254", "192.168.1.255"));
    }

    @Test
    public void testBoundaryValues() {
        assertEquals(1, IpAddressing.ipsBetween("0.0.0.0", "0.0.0.1"));
        assertEquals(1, IpAddressing.ipsBetween("255.255.255.254", "255.255.255.255"));
    }

    @Test
    public void testInvalidIpFormat() {
        assertThrows(IllegalArgumentException.class, () ->
            IpAddressing.ipsBetween("999.999.999.999", "10.0.0.1")
        );

        assertThrows(IllegalArgumentException.class, () ->
            IpAddressing.ipsBetween("10.0.0", "10.0.0.1")
        );

        assertThrows(IllegalArgumentException.class, () ->
            IpAddressing.ipsBetween("10.0.0.256", "10.0.0.1")
        );
    }

    @Test
    public void testNullAndEmptyInputs() {
        assertThrows(IllegalArgumentException.class, () ->
            IpAddressing.ipsBetween(null, "10.0.0.1")
        );

        assertThrows(IllegalArgumentException.class, () ->
            IpAddressing.ipsBetween("10.0.0.1", null)
        );

        assertThrows(IllegalArgumentException.class, () ->
            IpAddressing.ipsBetween("", "10.0.0.1")
        );
    }

    @Test
    public void testEndIpLessThanStartIp() {
        assertThrows(IllegalArgumentException.class, () ->
            IpAddressing.ipsBetween("10.0.0.50", "10.0.0.0")
        );

        assertThrows(IllegalArgumentException.class, () ->
            IpAddressing.ipsBetween("192.168.1.1", "192.168.0.1")
        );
    }

    @Test
    public void testInvalidCharacters() {
        assertThrows(IllegalArgumentException.class, () ->
            IpAddressing.ipsBetween("10.0.0.a", "10.0.0.1")
        );

        assertThrows(IllegalArgumentException.class, () ->
            IpAddressing.ipsBetween("10.0.0.-1", "10.0.0.1")
        );
    }

    @Test
    public void testPrivateIpRanges() {
        // Test common private IP ranges
        assertEquals(256, IpAddressing.ipsBetween("10.0.0.0", "10.0.1.0"));
        assertEquals(256, IpAddressing.ipsBetween("172.16.0.0", "172.16.1.0"));
        assertEquals(256, IpAddressing.ipsBetween("192.168.0.0", "192.168.1.0"));
    }
}
