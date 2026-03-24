import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Server
{
    private static final List<PrintWriter> writers = new CopyOnWriteArrayList<>();
    public static void main (String[] args) throws Exception
    {
        try (ServerSocket listener = new ServerSocket(9001))
        {
            System.out.println("The server is running at port 9001.") ;
            while (true)
                new Handler(listener.accept()).start();
        }
    }

public static class Handler extends Thread
{
    private final Socket socket ;
    public Handler (Socket socket)
    {
        this.socket = socket ;
    }
    @Override
    public void run()
    {
        try
        {
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true) ;
            out.println("SUBMITNAME") ;
            String name = in.readLine();
            System.out.println(name+" joined") ;
            writers.add(out);
            while(true)
            {
                String input = in.readLine();
                if (input == null)
                    break;
                for(PrintWriter writer : writers)
                    writer.println("MESSAGE " + name + " : " + input) ;
            }
        }
        catch (IOException e)
        {
            System.err.println(e) ;
        }
    }
}
}
