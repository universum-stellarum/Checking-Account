package br.api.universum.checkingaccount.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "account")
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(nullable = false)
    private Long id;

    public Long getId() {
        return id;
    }
}
