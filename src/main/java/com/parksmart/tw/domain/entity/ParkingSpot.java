package com.parksmart.tw.domain.entity;

import com.parksmart.tw.domain.type.ParkingCategory;
import com.parksmart.tw.domain.type.VehicleType;
import lombok.Getter;
import lombok.Setter;
import org.locationtech.jts.geom.Point;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * 停車點位 (ParkingSpot) 資料實體
 * 對應 spec 中的 ParkingSpot 資料模型
 */
@Getter
@Setter
@Entity
@Table(name = "parking_spot")
public class ParkingSpot {

    @Id
    @Column(updatable = false, nullable = false)
    private UUID id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private VehicleType type;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ParkingCategory category;

    /**
     * 地理位置點位 (經緯度)
     * 使用 PostGIS geography type 儲存，SRID 4326 (WGS 84)
     * 注意：需在 pom.xml 中加入 hibernate-spatial 依賴
     */
    @Column(columnDefinition = "geography(Point, 4326)", nullable = false)
    private Point location;

    @Column(nullable = false)
    private String name;

    private String address;

    @OneToMany(mappedBy = "parkingSpot", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<PricingRule> pricingRules = new ArrayList<>();

    @PrePersist
    public void prePersist() {
        if (this.id == null) {
            this.id = UUID.randomUUID();
        }
    }
}
