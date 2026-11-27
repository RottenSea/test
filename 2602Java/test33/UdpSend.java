package test33;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class UdpSend {
    public static void main(String[] args) {
        try (DatagramSocket ds = new DatagramSocket()) {
            String msg = "hello udp";
            byte[] data = msg.getBytes();

            InetAddress ip = InetAddress.getByName("127.0.0.1");
            DatagramPacket dp = new DatagramPacket(data, data.length, ip, 8888);
            ds.send(dp);

            System.out.println("已发送: " + msg);
            ds.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
