package test33;

import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class UdpRece {
    public static void main(String[] args) {
        DatagramSocket ds = null;
        try {
            ds = new DatagramSocket(8888);

            byte[] buf = new byte[1024];
            DatagramPacket dp = new DatagramPacket(buf, buf.length);

            ds.receive(dp);
            String msg = new String(dp.getData(), 0, dp.getLength());

            System.out.println("收到来自 " + dp.getAddress().getHostAddress()
                    + ":" + dp.getPort() + " 的消息: " + msg);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (ds != null) {
                ds.close();
            }
        }
    }
}
