package view;

import controller.PingThreads;

public class Main {
    public static void main(String[] args) {

        Thread t1 = new PingThreads("www.uol.com.br", "UOL");
        Thread t2 = new PingThreads("www.terra.com.br", "Terra");
        Thread t3 = new PingThreads("www.google.com.br", "Google");

        t1.start();
        t2.start();
        t3.start();
    }
}
