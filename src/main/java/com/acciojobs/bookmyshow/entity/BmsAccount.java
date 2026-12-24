package com.acciojobs.bookmyshow.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.AnyDiscriminatorImplicitValues;

@Entity
@Table(name="bms_account")
@Getter
@NoArgsConstructor
public class BmsAccount {
    @Id
    @Column(name = "customer_id")
    private Long customerId;

    @Column(name = "password_hash", nullable = false, length = 100)
    private String passwordHash;

    @Column(name = "is_admin", nullable = false)
    private boolean admin;

    public BmsAccount(Long customerId, String passwordHash, boolean admin){
        this.customerId = customerId;
        this.passwordHash = passwordHash;
        this.admin = admin;
    }

}
