package test34;

public class ChatTest {
    public static void main(String[] args) {
        int localPort = 8888;
        String targetIp = "127.0.0.1";
        int targetPort = 8889;

        if (args.length > 0) {
            localPort = Integer.parseInt(args[0]);
        }
        if (args.length > 1) {
            targetIp = args[1];
        }
        if (args.length > 2) {
            targetPort = Integer.parseInt(args[2]);
        }

        ChatReceiver receiver = new ChatReceiver(localPort);
        ChatSender sender = new ChatSender(targetIp, targetPort);

        receiver.start();
        sender.start();
    }
}
