package com.rikkeiedu.ss10_ls4.service;

import com.rikkeiedu.ss10_ls4.entity.Order;
import com.rikkeiedu.ss10_ls4.entity.Promotion;
import com.rikkeiedu.ss10_ls4.exception.BusinessException;
import com.rikkeiedu.ss10_ls4.repository.OrderRepository;
import com.rikkeiedu.ss10_ls4.repository.PromotionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service

@RequiredArgsConstructor

public class PromotionService {

    private final
    PromotionRepository promoRepo;

    private final
    OrderRepository orderRepo;

    public Promotion create(

            Promotion p

    ){

        return promoRepo.save(
                p
        );

    }

    public Order applyPromo(

            Long orderId,

            String promoCode

    ){

        if(
                promoCode.equals(
                        "EXPIRED"
                )){

            throw new
                    BusinessException(

                    "Mã giảm giá hết hạn"

            );

        }

        if(
                promoCode.equals(
                        "CRASH"
                )){

            throw new
                    NullPointerException(
                    "Crash"
            );

        }

        Promotion promo=

                promoRepo.findByCode(
                                promoCode
                        )

                        .orElseThrow(()->

                                new BusinessException(

                                        "Mã không tồn tại"

                                )

                        );

        if(
                !promo.getIsActive()
        ){

            throw new
                    BusinessException(

                    "Mã bị vô hiệu hóa"

            );

        }

        Order order=

                orderRepo.findById(
                                orderId
                        )

                        .orElseThrow(()->

                                new BusinessException(

                                        "Order không tồn tại"

                                )

                        );

        double discount=

                order.getTotalAmount()

                        *
                        promo.getDiscountPercent()

                        /100;

        order.setDiscountAmount(
                discount
        );

        order.setFinalAmount(

                order.getTotalAmount()

                        -discount

        );

        return orderRepo.save(
                order
        );

    }

}
