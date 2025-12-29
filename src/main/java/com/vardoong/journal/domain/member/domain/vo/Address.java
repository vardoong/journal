package com.vardoong.journal.domain.member.domain.vo;

import jakarta.persistence.Embeddable;
import lombok.Getter;

@Getter
@Embeddable
public class Address {

    private String roadNameAddr;
    private String dtlAddr;
    private String postcode;

    protected Address() {}

    public Address(String roadNameAddr, String dtlAddr, String postcode) {
        boolean roadBlank = roadNameAddr == null || roadNameAddr.isBlank();
        boolean dtlBlank = dtlAddr == null || dtlAddr.isBlank();
        boolean postBlank = postcode == null || postcode.isBlank();

        boolean allPresent = !roadBlank && !dtlBlank && !postBlank;

        if (!allPresent) {
            throw new IllegalArgumentException("주소는 도로명, 상세주소, 우편번호가 모두 있어야 합니다.");
        }

        if (roadNameAddr.length() > 255) {
            throw new IllegalArgumentException("도로명 주소가 너무 깁니다.");
        }
        if (dtlAddr.length() > 255) {
            throw new IllegalArgumentException("상세 주소가 너무 깁니다.");
        }
        if (postcode.length() > 5) {
            throw new IllegalArgumentException("우편번호가 너무 깁니다.");
        }

        this.roadNameAddr = roadNameAddr;
        this.dtlAddr = dtlAddr;
        this.postcode = postcode;
    }

}