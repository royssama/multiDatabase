package com.sample.test.kfc.a.tr.tra.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Entity
@Table(name = "A_KFC_MENU")
@SequenceGenerator(
        name = "aTraMenuSeq",
        sequenceName = "SEQ_A_KFC_MENU",
        allocationSize = 1
)
public class ATraMenu {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "aTraMenuSeq")
    @Column(name = "MENU_ID")
    private Long id;

    @Column(name = "MENU_NAME", nullable = false, length = 100)
    private String menuName;

    @Column(name = "PRICE", nullable = false)
    private Integer price;

    @Column(name = "DESCRIPTION", length = 500)
    private String description;

    public void update(String menuName, Integer price, String description) {
        this.menuName = menuName;
        this.price = price;
        this.description = description;
    }
}
