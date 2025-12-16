package com.vardoong.journal.domain.member.domain.model;

import com.vardoong.journal.domain.member.domain.vo.Address;
import com.vardoong.journal.domain.member.domain.vo.Email;
import com.vardoong.journal.domain.member.domain.vo.MobileNo;
import com.vardoong.journal.global.entity.BaseAuditEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Entity
@Table(name = "member")
public class Member extends BaseAuditEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Embedded
    @AttributeOverride(
            name = "value",
            column = @Column(name = "email", nullable = false, length = 40)
    )
    private Email email;

    @Column(name = "password", nullable = false, length = 60)
    private String password;

    @Column(name = "name", nullable = false, length = 50)
    private String name;

    @Embedded
    @AttributeOverride(
            name = "value",
            column = @Column(name = "mobile_no", nullable = false, length = 30)
    )
    private MobileNo mobileNo;

    @Column(name = "nickname", nullable = false, length = 20)
    private String nickname;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private MemberStatus status = MemberStatus.ACTIVE;

    @Builder.Default
    @Column(name = "locked", nullable = false)
    private boolean locked = false;

    @Embedded
    private Address address;

    @Builder.Default
    @OneToMany(fetch = FetchType.LAZY, mappedBy = "member", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<MemberRole> roles = new HashSet<>();

    public List<String> getRoleNames() {
        return roles.stream()
                .map(memberRole -> memberRole.getId().getRole().name())
                .toList();
    }

    public void changeName(String newName) {
        this.name = newName;
    }

    public void update(
            String name,
            String roadNameAddr,
            String dtlAddr,
            String postcode
    ) {
        applyIfHasText(name, this::changeName);

        boolean allBlank =
                (roadNameAddr == null || roadNameAddr.isBlank()) &&
                        (dtlAddr == null || dtlAddr.isBlank()) &&
                        (postcode == null || postcode.isBlank());

        // 전부 비어 있으면 주소 변경 안 함
        if (allBlank) {
            return;
        }

        this.address = new Address(roadNameAddr, dtlAddr, postcode);
    }

    public void addRole(Role role) {
        MemberRoleId memberRoleId = new MemberRoleId(null, role); // memberId 는 @MapsId 로 채워짐

        MemberRole memberRole = MemberRole.builder()
                .id(memberRoleId)
                .member(this)
                .build();

        this.roles.add(memberRole);
    }

    private void applyIfHasText(String value, Consumer<String> setter) {
        if (value != null && !value.isBlank()) {
            setter.accept(value);
        }
    }
}