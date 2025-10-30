package service;

import java.net.http.HttpClient;

public class HttpClientFactory {

    private static HttpClient client;

    private HttpClientFactory() {
    }

    public static HttpClient getClient() {
        if (client == null) {
            client = HttpClient.newBuilder()
                    .version(HttpClient.Version.HTTP_2)
                    .build();
        }
        return client;
    }
}
