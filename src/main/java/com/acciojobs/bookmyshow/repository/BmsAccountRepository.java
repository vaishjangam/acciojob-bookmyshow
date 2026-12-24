package com.acciojobs.bookmyshow.repository;

import com.acciojobs.bookmyshow.entity.BmsAccount;
import com.acciojobs.bookmyshow.entity.BmsCustomer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BmsAccountRepository extends JpaRepository<BmsAccount, Long> {
//    boolean existByEmail(String email);


}
