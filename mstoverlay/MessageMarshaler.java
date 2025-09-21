package cs455.mstoverlay;

import java.io.*;

public class MessageMarshaler {

    public static byte[] marshalRegRequest(String nodeId, String ip, int port) {
        try {
            ByteArrayOutputStream byteStream = new ByteArrayOutputStream();
            DataOutputStream out = new DataOutputStream(byteStream);

            out.writeInt(1); // Message type  REGISTER_REQUEST
            out.writeUTF(nodeId);
            out.writeUTF(ip);
            out.writeInt(port);

            return byteStream.toByteArray();
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static RegisterRequest unmarshalRegRequest(byte[] data) {
        try {
            ByteArrayInputStream byteStream = new ByteArrayInputStream(data);
            DataInputStream in = new DataInputStream(byteStream);

            int messageType = in.readInt();
            if (messageType != 1) {
                throw new IOException("Invalid message type for RegisterRequest");
            }

            String nodeId = in.readUTF();
            String ip = in.readUTF();
            int port = in.readInt();

            return new RegisterRequest(nodeId, ip, port);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }


