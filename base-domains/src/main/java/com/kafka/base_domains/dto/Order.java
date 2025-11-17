package com.kafka.base_domains.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Order {
    private String orderId;
    private String name;
    private String qty;
    private double price;
}
