package com.example.ecommerce.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "order_item")
@Data
public class OrderItems {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "order_id")
    private Orders order;

    @JoinColumn(name = "products_id")
    @ManyToOne
    private Products product;

    private Integer quantity;
    @Column(name = "unit_price", nullable = false)
    private Long unitPrice;

}
