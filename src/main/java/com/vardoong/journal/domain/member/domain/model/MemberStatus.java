package com.vardoong.journal.domain.member.domain.model;

public enum MemberStatus {
    ACTIVE,
    SUSPENDED,
    WITHDRAWN;

    public boolean isLoginAllowed() {
        return this == ACTIVE;
    }
}
