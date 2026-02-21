
package com.wellsfargo.counselor.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Security {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String name;

    @Column
    private String category;

    @OneToMany(mappedBy = "security")
    private List<SecurityTransaction> transactions;

    public Security() {}

    public Security(String name, String category) {
        this.name = name;
        this.category = category;
    }

    public Long getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public List<SecurityTransaction> getTransactions() { return transactions; }
    public void setTransactions(List<SecurityTransaction> transactions) {
        this.transactions = transactions;
    }
}