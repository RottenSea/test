package test35;

import java.io.InputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class TcpServer {
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(10003);
        while (true) {
            Socket s = ss.accept();
            String ip = s.getInetAddress().getHostAddress();
            System.out.println(ip + ".....connected");
            InputStream in = s.getInputStream();
            byte[] buf = new byte[1024];
            int len = in.read(buf);
            String msg = new String(buf, 0, len);
            System.out.println(msg);
            s.getOutputStream().write(msg.toUpperCase().getBytes());
            s.close();
        }
    }
}
