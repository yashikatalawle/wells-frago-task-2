package com.wellsfargo.counselor.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Portfolio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "client_id")
    private Client client;

    @OneToMany(mappedBy = "portfolio")
    private List<SecurityTransaction> transactions;

    public Portfolio() {}

    public Portfolio(Client client) {
        this.client = client;
    }

    public Long getId() { return id; }

    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }

    public List<SecurityTransaction> getTransactions() { return transactions; }
    public void setTransactions(List<SecurityTransaction> transactions) {
        this.transactions = transactions;
    }
}