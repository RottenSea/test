package test33;

import java.net.InetAddress;
import java.net.UnknownHostException;

public class Test {
    public static void main(String[] args) {
        try {
            InetAddress ia = InetAddress.getLocalHost();

            System.out.println("name: " + ia.getHostName());
            System.out.println("address: " + ia.getHostAddress());
        } catch (UnknownHostException e) {
            e.printStackTrace();
        }
    }
}
