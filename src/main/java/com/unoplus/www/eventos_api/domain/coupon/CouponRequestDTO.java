package com.unoplus.www.eventos_api.domain.coupon;

public record CouponRequestDTO(String code, Integer discount, Long valid) {
}
