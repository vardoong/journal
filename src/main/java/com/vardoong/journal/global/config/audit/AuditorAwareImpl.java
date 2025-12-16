package com.vardoong.journal.global.config.audit;

import com.vardoong.journal.global.security.MemberPrincipal;
import org.jspecify.annotations.NullMarked;
import org.springframework.data.domain.AuditorAware;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@NullMarked
public class AuditorAwareImpl implements AuditorAware<Long> {

    @Override
    public Optional<Long> getCurrentAuditor() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null
                || !authentication.isAuthenticated()
                || authentication instanceof AnonymousAuthenticationToken) {
            // 로그인 안 된 상태면 null 반환 (createdBy/updatedBy 도 null)
            return Optional.empty();
        }

        Object principal = authentication.getPrincipal();

        if (principal instanceof MemberPrincipal memberPrincipal) {
            return Optional.of(memberPrincipal.memberId());
        }

        // 예상한 타입이 아니면 null 처리
        return Optional.empty();
    }
}