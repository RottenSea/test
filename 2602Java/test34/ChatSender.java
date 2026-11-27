package test34;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class ChatSender extends Thread {
    private DatagramSocket ds;
    private String ip;
    private int port;

    public ChatSender(String ip, int port) {
        this.ip = ip;
        this.port = port;
        try {
            ds = new DatagramSocket();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void run() {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        try {
            while (true) {
                String line = br.readLine();
                if (line == null || line.equals("bye")) {
                    break;
                }
                byte[] data = line.getBytes();
                DatagramPacket dp = new DatagramPacket(data, data.length,
                        InetAddress.getByName(ip), port);
                ds.send(dp);
            }
            System.out.println("[发送端] 已退出");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (ds != null) {
                ds.close();
            }
        }
    }
}
