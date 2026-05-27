package com.rikkeiedu.ss10_ls4.repository;

import com.rikkeiedu.ss10_ls4.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface
OrderRepository

        extends JpaRepository
        <Order,Long> {

}
