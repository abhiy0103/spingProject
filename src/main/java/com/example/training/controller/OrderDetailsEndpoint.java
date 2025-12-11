package com.example.training.controller;

import com.example.mycourse.OrderDetails;
import com.example.mycourse.OrderRequest;
import com.example.mycourse.OrderResponse;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;



@Endpoint
public class OrderDetailsEndpoint {
    @PayloadRoot(namespace = "http://example.com/myCourse", localPart = "OrderRequest")
    @ResponsePayload
    public OrderResponse processOrderDetails(@RequestPayload OrderRequest req) {
        // Implementation goes here
        OrderResponse odr = new OrderResponse();
        OrderDetails det= new OrderDetails();
        // Set properties of odr as needed
        det.setEmail("abh@test");
        det.setName("Sample Product");
        det.setPhone(req.getCustomerId());
        odr.setOrderDetails(det);
        return odr;
    }
}
