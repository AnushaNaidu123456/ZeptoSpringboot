package com.example.springbootzepto.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {
    @Id
    //@GeneratedValue(strategy = GenerationType.SEQUENCE)  for autoincrement
    private Integer uid;
    //@Column(name="uname") if specific col name is required
    private String username;
    private String useraddress;
    private Long userphone;
}
