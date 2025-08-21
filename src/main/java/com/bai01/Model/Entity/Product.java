package com.bai01.Model.Entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "product")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long productId;

    @Column(name = "productName", nullable = false, columnDefinition = "varchar(100)", unique = true)
    private String productName;

    @Column(name = "description", nullable = false, columnDefinition = "text")
    private String Description;

    @Column(name = "price", nullable = false, columnDefinition = "double check(price > 0)")
    private double price;

    @JoinColumn(name = "categoryId")
    private long categoryId;
}
