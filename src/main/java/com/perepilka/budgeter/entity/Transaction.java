package com.perepilka.budgeter.entity;


import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name="transactions")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private Date date;
    private float amount;
    private 

}
