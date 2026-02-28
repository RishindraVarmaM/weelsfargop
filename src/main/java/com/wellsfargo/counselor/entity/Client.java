package com.wellsfargo.counselor.entity;

import jakarta.persistence.*;

@Entity
public class Client {

    @Id
    @GeneratedValue
    private long clientId;

    @Column(nullable = false)
    private String name;

    protected Client() {}

    public Client(String name) {
        this.name = name;
    }

    public long getClientId() { return clientId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}