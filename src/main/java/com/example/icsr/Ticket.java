package com.example.icsr;

import java.util.Random;

public class Ticket {
    public Ticket () {

    }
    public static String generateTicketId () {
        int RandomNumber = new Random().nextInt(12345) + 10000;
        return Integer.toString(RandomNumber);

    }
}
