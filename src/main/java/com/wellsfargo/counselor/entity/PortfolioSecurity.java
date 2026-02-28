package com.wellsfargo.counselor.entity;

import jakarta.persistence.*;

@Entity
public class PortfolioSecurity {

    @Id
    @GeneratedValue
    private long id;

    @Column(nullable = false)
    private int quantity;

    protected PortfolioSecurity() {}

    public PortfolioSecurity(int quantity) {
        this.quantity = quantity;
    }

    public long getId() { return id; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}