package com.example.springbootzepto.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Orders {
    @Id
    private Integer oid;
    @ManyToOne//creating object User user;
    @JoinColumn(name="uid")
    User user;
    @ManyToOne
    @JoinColumn(name = "pid")
    Product product;
    private Integer quantity;
    private String orderstatus;
}
