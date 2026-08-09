package com.dskim.map;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.ManyToOne;

import lombok.Data;

@Data
@Entity
public class FavoritePlace {

    private @Id @GeneratedValue Long id;

    // 카카오맵이 내려주는 장소 고유 id (중복 즐겨찾기 방지에 사용)
    private String kakaoPlaceId;

    private String placeName;
    private String addressName;
    private String phone;
    private String x;
    private String y;

    private @ManyToOne UserAccount userAccount;

    private String createdDtm;

    protected FavoritePlace() {}

    public FavoritePlace(String kakaoPlaceId, String placeName, String addressName,
                         String phone, String x, String y, String createdDtm, UserAccount userAccount) {
        this.kakaoPlaceId = kakaoPlaceId;
        this.placeName = placeName;
        this.addressName = addressName;
        this.phone = phone;
        this.x = x;
        this.y = y;
        this.createdDtm = createdDtm;
        this.userAccount = userAccount;
    }
}