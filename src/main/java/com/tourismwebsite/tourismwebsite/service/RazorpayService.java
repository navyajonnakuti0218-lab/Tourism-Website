package com.tourismwebsite.tourismwebsite.service;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.razorpay.Order;
import com.razorpay.RazorpayClient;

@Service
public class RazorpayService {

    @Value("${razorpay.key.id}")
    private String keyId;

    @Value("${razorpay.key.secret}")
    private String keySecret;

    public RazorpayClient getClient() throws Exception {
        return new RazorpayClient(keyId, keySecret);
    }

    public String createOrder(int amount) throws Exception {

        RazorpayClient client = getClient();

        JSONObject options = new JSONObject();
        options.put("amount", amount * 100); // paise
        options.put("currency", "INR");
        options.put("receipt", "receipt_" + System.currentTimeMillis());
System.out.println(options.toString());
        Order order = client.orders.create(options);

        return order.toString();
    }
}