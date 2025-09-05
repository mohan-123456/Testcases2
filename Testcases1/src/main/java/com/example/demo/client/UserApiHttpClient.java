package com.example.demo.client;

import org.apache.hc.client5.http.classic.methods.*;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.io.entity.StringEntity;

public class UserApiHttpClient {

    private static final String BASE_URL = "http://localhost:8080/users";

    public static void main(String[] args) throws Exception {
        try (CloseableHttpClient client = HttpClients.createDefault()) {

            // 1. Create User
            HttpPost post = new HttpPost(BASE_URL);
            post.setHeader("Content-Type", "application/json");
            post.setEntity(new StringEntity("{\"name\":\"Mohan\",\"email\":\"mohan@example.com\"}"));
            var postResponse = client.execute(post);
            System.out.println("POST Status: " + postResponse.getCode());

            // 2. Get All Users
            HttpGet get = new HttpGet(BASE_URL);
            var getResponse = client.execute(get);
            System.out.println("GET Status: " + getResponse.getCode());

            // 3. Update User (id=1 for demo)
            HttpPut put = new HttpPut(BASE_URL + "/1");
            put.setHeader("Content-Type", "application/json");
            put.setEntity(new StringEntity("{\"name\":\"Mohan Updated\",\"email\":\"mohan.updated@example.com\"}"));
            var putResponse = client.execute(put);
            System.out.println("PUT Status: " + putResponse.getCode());

            // 4. Delete User (id=1 for demo)
            HttpDelete delete = new HttpDelete(BASE_URL + "/1");
            var deleteResponse = client.execute(delete);
            System.out.println("DELETE Status: " + deleteResponse.getCode());
        }
    }
}
