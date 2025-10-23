package com.ipcounter;

import java.util.Scanner;
import java.util.regex.Pattern;

/**
 * IP Address Counter - Calculates the number of IP addresses between two IPv4 addresses.
 *
 * This class provides functionality to count the number of IP addresses between
 * two given IPv4 addresses (inclusive of start, exclusive of end).
 */
public class IpAddressing {

    private static final Pattern IP_PATTERN = Pattern.compile(
        "^((25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\.){3}(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)$"
    );
    private static final int OCTET_BASE = 256;
    private static final int OCTETS_COUNT = 4;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter start IP address: ");
            String start = scanner.next();

            System.out.print("Enter end IP address: ");
            String end = scanner.next();

            long count = ipsBetween(start, end);
            System.out.println("Number of IP addresses between them: " + count);

        } catch (IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
            System.exit(1);
        } finally {
            scanner.close();
        }
    }

    /**
     * Calculates the number of IP addresses between two IPv4 addresses.
     *
     * @param start The starting IPv4 address (included in count)
     * @param end The ending IPv4 address (excluded from count)
     * @return The number of addresses between start and end
     * @throws IllegalArgumentException if either IP is invalid or end is less than start
     */
    public static long ipsBetween(String start, String end) {
        validateIpAddress(start);
        validateIpAddress(end);

        long startIp = ipToLong(start);
        long endIp = ipToLong(end);

        if (endIp < startIp) {
            throw new IllegalArgumentException(
                "End IP address must be greater than or equal to start IP address"
            );
        }

        return endIp - startIp;
    }

    /**
     * Converts an IPv4 address string to its long integer representation.
     *
     * IPv4 addresses are 32-bit numbers represented as four octets (0-255).
     * This method converts them to a single long value by treating each octet
     * as a digit in base-256 number system.
     *
     * Example: "192.168.1.1" = 192*256^3 + 168*256^2 + 1*256 + 1 = 3232235777
     *
     * @param ip The IPv4 address string (e.g., "192.168.1.1")
     * @return The long representation of the IP address
     * @throws IllegalArgumentException if the IP format is invalid
     */
    private static long ipToLong(String ip) {
        String[] octets = ip.split("\\.");

        if (octets.length != OCTETS_COUNT) {
            throw new IllegalArgumentException("Invalid IP address format: " + ip);
        }

        long result = 0;

        for (int i = 0; i < OCTETS_COUNT; i++) {
            int octet = Integer.parseInt(octets[i]);

            if (octet < 0 || octet > 255) {
                throw new IllegalArgumentException(
                    "Invalid octet value: " + octet + " (must be 0-255)"
                );
            }

            result = result * OCTET_BASE + octet;
        }

        return result;
    }

    /**
     * Validates that a string is a properly formatted IPv4 address.
     *
     * @param ip The IP address string to validate
     * @throws IllegalArgumentException if the IP address is null or invalid
     */
    private static void validateIpAddress(String ip) {
        if (ip == null || ip.trim().isEmpty()) {
            throw new IllegalArgumentException("IP address cannot be null or empty");
        }

        if (!IP_PATTERN.matcher(ip).matches()) {
            throw new IllegalArgumentException("Invalid IP address format: " + ip);
        }
    }
}
