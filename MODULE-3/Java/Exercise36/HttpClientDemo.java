package Exercise36;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class HttpClientDemo {

    public static void main(String[] args) {
        // create an HttpClient with default settings
        HttpClient httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .followRedirects(HttpClient.Redirect.NORMAL)
                .build();

        // --- GET request example ---
        try {
            HttpRequest getRequest = HttpRequest.newBuilder()
                    .uri(URI.create("https://jsonplaceholder.typicode.com/posts/1"))
                    .GET()
                    .timeout(Duration.ofSeconds(15))
                    .build();

            HttpResponse<String> getResponse = httpClient.send(getRequest,
                    HttpResponse.BodyHandlers.ofString());

            System.out.println("=== GET Response ===");
            System.out.println("Status code: " + getResponse.statusCode());
            System.out.println("Body:");
            System.out.println(getResponse.body());

        } catch (Exception ex) {
            System.err.println("GET request failed: " + ex.getMessage());
        }

        // --- POST request example ---
        try {
            String jsonPayload = """
                    {
                        "title": "New Post",
                        "body": "This is a test post body.",
                        "userId": 42
                    }
                    """;

            HttpRequest postRequest = HttpRequest.newBuilder()
                    .uri(URI.create("https://jsonplaceholder.typicode.com/posts"))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(jsonPayload))
                    .timeout(Duration.ofSeconds(15))
                    .build();

            HttpResponse<String> postResponse = httpClient.send(postRequest,
                    HttpResponse.BodyHandlers.ofString());

            System.out.println("\n=== POST Response ===");
            System.out.println("Status code: " + postResponse.statusCode());
            System.out.println("Body:");
            System.out.println(postResponse.body());

        } catch (Exception ex) {
            System.err.println("POST request failed: " + ex.getMessage());
        }
    }
}
