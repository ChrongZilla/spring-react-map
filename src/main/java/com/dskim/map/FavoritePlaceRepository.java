package com.dskim.map;

import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface FavoritePlaceRepository extends PagingAndSortingRepository<FavoritePlace, Long> {

    @Override
    FavoritePlace save(@Param("favoritePlace") FavoritePlace favoritePlace);

    // 로그인한 사용자의 즐겨찾기만 조회 (Spring Data가 메서드 이름을 해석해서 쿼리를 자동 생성)
    List<FavoritePlace> findByUserAccount(@Param("userAccount") UserAccount userAccount);
}