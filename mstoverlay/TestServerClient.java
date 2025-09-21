package cs455.mstoverlay;



	import java.io.*;
	import java.net.Socket;

	public class TestServerClient {
	    public static void main(String[] args) {
	        String host = "localhost"; // or your server's IP
	        int port = 5008;           

	        try (
	            Socket socket = new Socket(host, port);
	            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
	            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))
	        ) {
	            System.out.println("Connected to Registry at " + host + ":" + port);

	            // message to the server
	            out.println("Hello TestServerClient!");

	            // reply from the server
	            String response = in.readLine();
	            if (response != null) {
	                System.out.println("Server replied: " + response);
	            } else {
	                System.out.println("No reply from server.");
	            }

	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }
	}


