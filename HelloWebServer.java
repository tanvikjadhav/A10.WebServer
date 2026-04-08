import java.io.IOException;
import java.net.InetSocketAddress;
import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpContext;
import java.io.OutputStream;
import java.time.LocalDate;

public class HelloWebServer {

    public static void main(String[] args) throws IOException {

        HttpServer server = HttpServer.create(new InetSocketAddress(8000), 0);
        HttpContext context = server.createContext("/test");

        context.setHandler(exchange -> {
            System.out.println("Server Received HTTP Request");

            // Get query string
            String query = exchange.getRequestURI().getQuery();

            String course_value = "";
            String instructor_value = "";

            // Split parameters
            if (query != null) {
                String[] params = query.split("&");

                for (String p : params) {
                    String[] pair = p.split("=");

                    if (pair.length == 2) {

                        if (pair[0].equals("course")) {
                            course_value = pair[1];
                        }

                        if (pair[0].equals("instructor")) {
                            instructor_value = pair[1].replace("%20", " ");
                        }
                    }
                }
            }

            // Build response
            String response = "Hello " + instructor_value +
                    "! <br/> I hope you are having a great " +
                    LocalDate.now();

            // Send HTML response
            exchange.getResponseHeaders().add("Content-type", "text/html");
            exchange.sendResponseHeaders(200, response.length());

            OutputStream os = exchange.getResponseBody();
            os.write(response.getBytes());
            os.close();
        });

        server.start();
        System.out.println("Hello Web Server Running...");
    }
}
