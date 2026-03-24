import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Server
{

    public static void main(String[] args)
    {
        int port = 25000;

        try (ServerSocket serverSocket = new ServerSocket(port))
        {
            System.out.println("Server started and listening on port 25000");
            while (true)
            {
                try (Socket socket = serverSocket.accept())
                {
                    InputStream is = socket.getInputStream();
                    BufferedReader br = new BufferedReader(new InputStreamReader(is));
                    String number = br.readLine();
                    System.out.println("Message received from client: " + number);

                    String returnMessage;
                    try
                    {
                        int numberInIntFormat = Integer.parseInt(number);
                        int returnValue = numberInIntFormat * 2;
                        returnMessage = returnValue + "\n";
                    }
                    catch (NumberFormatException e)
                    {
                        returnMessage = "Please send a proper number\n";
                    }

                    OutputStream os = socket.getOutputStream();
                    BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(os));
                    bw.write(returnMessage);
                    bw.flush();
                    System.out.println("Message sent to client: " + returnMessage);
                }
            }
        }
        catch (Exception e)
        {
            System.err.println("Server error: " + e.getMessage());
        }
    }
}
