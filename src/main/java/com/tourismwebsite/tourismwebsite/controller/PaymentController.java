package com.tourismwebsite.tourismwebsite.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.tourismwebsite.tourismwebsite.service.RazorpayService;

import java.util.Map;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class PaymentController {

    @Autowired
    private RazorpayService razorpayService;

   @PostMapping("/create-order")
@ResponseBody
public String createOrder(@RequestBody Map<String, Object> data) throws Exception {

   double amount = Double.parseDouble(data.get("amount").toString());

    System.out.println("Amount from frontend = " + amount);

    return razorpayService.createOrder((int) amount);
}
}