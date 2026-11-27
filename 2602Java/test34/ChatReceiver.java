package test34;

import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class ChatReceiver extends Thread {
    private DatagramSocket ds;

    public ChatReceiver(int port) {
        try {
            ds = new DatagramSocket(port);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void run() {
        byte[] buf = new byte[1024];
        while (true) {
            try {
                DatagramPacket dp = new DatagramPacket(buf, buf.length);
                ds.receive(dp);
                String msg = new String(dp.getData(), 0, dp.getLength());
                System.out.println("\n[收到] " + dp.getAddress().getHostAddress() + " : " + msg);
            } catch (Exception e) {
                break;
            }
        }
    }

    public void close() {
        if (ds != null) {
            ds.close();
        }
    }
}
