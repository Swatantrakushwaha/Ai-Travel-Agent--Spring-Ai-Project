package com.ai_agent.Tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

import java.util.Map;


@Component
public class OrderTools {


    private final Map<Integer, String> orders = Map.of(
            1023,"Shipped - arriving tomorrow",
            1024,"Processing- not yet Shipped",
            1025,"Cancelled-out of stock",
            1026,"Shipped - arriving next week"
    );


    @Tool(description = "get the Status of an customer order by its Order ID")
    public String getOrderStatus(String orderId){
        return  orders.getOrDefault(orderId, "Order not found");

    }



    @Tool(description = "Cancel a customer order by its order Id ")
    public String cancelOrder(String oderId){

        if (orders.containsKey(oderId)){
            return "Order" + oderId + "has been cancelled";
        }

        else {
            return "order Not found";
        }
    }




}
