package com.parksmart.tw.domain.entity;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalTime;
import java.util.UUID;

/**
 * 費率規則 (PricingRule) 資料實體
 * 對應 spec 中的 PricingRule 資料模型
 */
@Getter
@Setter
@Entity
@Table(name = "pricing_rule")
public class PricingRule {

    @Id
    @Column(updatable = false, nullable = false)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "spot_id", nullable = false)
    private ParkingSpot parkingSpot;

    /**
     * 計費單位金額 (例如: 20 元)
     */
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal unitPrice;

    /**
     * 計費單位時間 (例如: 30 分鐘)
     */
    @Column(nullable = false)
    private Integer unitMinutes;

    /**
     * 是否為累進費率
     */
    private boolean progressive;

    /**
     * 當日最高上限金額
     */
    @Column(precision = 10, scale = 2)
    private BigDecimal dailyMax;

    /**
     * 收費開始時間 (例如: 08:00)
     */
    private LocalTime chargePeriodStart;

    /**
     * 收費結束時間 (例如: 20:00)
     */
    private LocalTime chargePeriodEnd;

    /**
     * 是否僅限假日收費 (若為 false，則可能為平日收費或每日收費)
     */
    private boolean holidayOnly;

    @PrePersist
    public void prePersist() {
        if (this.id == null) {
            this.id = UUID.randomUUID();
        }
    }
}
