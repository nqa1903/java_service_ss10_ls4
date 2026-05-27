package com.rikkeiedu.ss10_ls4.controller;

import com.rikkeiedu.ss10_ls4.dto.PromoApplyRequest;
import com.rikkeiedu.ss10_ls4.entity.Order;
import com.rikkeiedu.ss10_ls4.entity.Promotion;
import com.rikkeiedu.ss10_ls4.service.PromotionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

@RequestMapping(
        "/api/promo"
)

@RequiredArgsConstructor

public class
PromotionController {

    private final
    PromotionService service;

    @PostMapping

    public Promotion create(

            @Valid

            @RequestBody

            Promotion p

    ){

        return
                service.create(p);

    }

    @PostMapping(
            "/apply"
    )

    public Order apply(

            @RequestBody

            PromoApplyRequest req

    ){

        return service.applyPromo(

                req.getOrderId(),

                req.getPromoCode()

        );

    }

}