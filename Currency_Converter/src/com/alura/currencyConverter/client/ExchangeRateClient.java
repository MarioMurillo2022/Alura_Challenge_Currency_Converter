package com.alura.currencyConverter.client;

import com.alura.currencyConverter.model.Currency;
import com.google.gson.Gson;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ExchangeRateClient {

    public Currency exchangeRate (String baseCode, String targetCode, double amount) {

        String apiKey = "YourApiKey";
        URI direction = URI.create(
                "https://v6.exchangerate-api.com/v6/"
                        + apiKey
                        + "/pair/"
                        + baseCode
                        + "/"
                        + targetCode
                        + "/"
                        + amount
        );

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(direction)
                .build();

        HttpResponse <String> response = null;
        try {
            response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());
            return new Gson().fromJson(response.body(), Currency.class);
        } catch (Exception e) {
            throw new RuntimeException("Algo salió mal");
        }

    }


}
