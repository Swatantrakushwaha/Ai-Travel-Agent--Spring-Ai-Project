package com.ai_agent.Tools;


import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class InventoryTools {


    public Map<String, Integer> stock = Map.of(
            "headphone", 1,
            "Laptop",50,
            "Iphone" , 9,
            "charger",80

    );




}
