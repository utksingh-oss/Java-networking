package org.example.example1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.*;

public class Google {
    private static final String EXCEPTION_OCCURRED_WHILE_CONNECTING_TO_SITE = "Exception occurred while connecting to %s, ex: %s";
    private static final String GOOGLE_URL = "http://www.google.com";

    public static void printHostDetails() {
        try {
            InetAddress address = InetAddress.getByName("www.google.com");
            System.out.println("Canonical Host Name: " + address.getCanonicalHostName());
            System.out.println("Host Address: " + address.getHostAddress());
            System.out.println("Host Name: " + address.getHostName());
        } catch (UnknownHostException ex) {
            System.out.println(String.format(EXCEPTION_OCCURRED_WHILE_CONNECTING_TO_SITE, GOOGLE_URL, ex));
        }
    }

    public static void connectToGoogle() {
        try {
            URL url = URI.create(GOOGLE_URL).toURL();
            URLConnection urlConnection = url.openConnection();
            BufferedReader br = new BufferedReader(
                    new InputStreamReader(
                            urlConnection.getInputStream()
                    )
            );
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            br.close();
        } catch (IOException ex) {
            System.out.println(
                    String.format(EXCEPTION_OCCURRED_WHILE_CONNECTING_TO_SITE, GOOGLE_URL, ex)
            );
        }
    }
}
