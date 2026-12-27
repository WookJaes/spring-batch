package com.batch.settlement.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalDate;

@Entity
@Getter
@ToString
@Table(name = "orders")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Orders {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerName;        // 주문자명
    @Column(nullable = false)
    private String storeName;           // 가맹점명
    @Column(nullable = false)
    private Integer amount;             // 주문금액
    @Column(nullable = false)
    private LocalDate orderDate;        // 주문 일자 (YYYY-MM-DD)

    public Orders(String customerName, String storeName, Integer amount, LocalDate orderDate) {
        this.customerName = customerName;
        this.storeName = storeName;
        this.amount = amount;
        this.orderDate = orderDate;
    }
}
