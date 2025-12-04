package com.vardoong.journal.domain.member.api.dto.request;

public record MemberUpdateRequest(
        String name,
        String roadNameAddr,
        String dtlAddr,
        String postcode
) {}
