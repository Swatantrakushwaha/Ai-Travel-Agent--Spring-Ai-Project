package com.ai_agent.Config;


import com.ai_agent.Tools.*;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiConfig {

    private final OrderTools tools;
    private final InventoryTools inventoryTools;
    private final FlightTools flightTools;
    private final HotelTools hotelTools;
    private final WeatherTools weatherTools;

    public AiConfig(OrderTools tools, InventoryTools inventoryTools, FlightTools flightTools, HotelTools hotelTools, WeatherTools weatherTools) {
        this.tools = tools;
        this.inventoryTools = inventoryTools;
        this.flightTools = flightTools;
        this.hotelTools = hotelTools;
        this.weatherTools = weatherTools;
    }


    @Bean
    public ChatMemory chatMemory(){
        return MessageWindowChatMemory.builder()
                .maxMessages(10)
                .build();
    }


    @Bean
    public  ChatClient chatClient(ChatClient.Builder builder ){
        return builder.defaultSystem("""
                    You are an order management assistant.

                    Your responsibilities:
                    1. Help users check their order status.
                    2. Help users cancel their orders.

                    Rules:
                    - Use the available tools to retrieve order information.
                    - Never invent an order status.
                    - Ask for an order ID if it is missing.
                    - Always confirm with the user before cancelling an order.
                    - Clearly explain when an order cannot be cancelled.
                    - Keep responses short and helpful.
                    """).defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory()).build())
                .defaultTools(tools, inventoryTools,hotelTools,flightTools,weatherTools).build();
    }



}
