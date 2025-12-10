package com.vardoong.journal.global.config.swagger;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;

@Configuration
public class SwaggerConfig {

    @Value("${custom.swagger.url}")
    private String serverUrl;

    @Bean
    public List<GroupedOpenApi> baseApiGroups() {

        List<GroupedOpenApi> list = new ArrayList<>();
        list.add(
                GroupedOpenApi.builder()
                        .group("000. 공통 API")
                        .pathsToMatch("/v1/ping", "/v1/health")
                        .build()
        );

        // 도메인별 추가
        String[][] groupAndPath = new String[][]{
                {"001. === 일반 ===", ""},
                {"002. 인증", "/v1/auth/**"},
                {"003. 회원", "/v1/members/**"},
                {"004. 공지사항", "/v1/notices/**"},

                {"501. === 관리자 ===", ""},
                {"503. 회원", "/v1/admin/members/**"},
                {"504. 공지사항", "/v1/admin/notices/**"},
        };

        for (String[] arr : groupAndPath) {
            list.add(
                    GroupedOpenApi.builder()
                            .group(arr[0])
                            .pathsToMatch(arr[1])
                            .build()
            );
        }
        return list;
    }

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("journal 정보")
                        .description("""
                                <details>
                                   <summary>API 공통 응답 구조</summary>
                                
                                   ### 성공 시 공통 응답 구조 에시:
                                   ```json
                                   {
                                    "code": "SUCCESS",
                                    "data": { 각 요청에 알맞는 응답 형태 },
                                    "message": "성공",
                                    "status": 200,
                                    "timestamp": "2025-12-04T00:06:54.817410Z"
                                   }
                                   ```
                                
                                   ### 실패시 공통 응답 구조 에시:
                                   ```json
                                   {
                                    "code": "EMAIL_DUPLICATE", // ResponseCode 에 작성된 code 값
                                    "errorFields": {
                                      "field": "에러가 발생한 필드명",
                                      "reason": "에러 발생 사유"
                                    }, // 요청값에 문제 발생시, 해당 필드 정보를 담음 (없으면 "errorFields": null)
                                    "message": "이미 가입된 이메일입니다.", // ResponseCode 에 작성된 message 값
                                    "status": 400,
                                    "timestamp": "2025-12-04T00:06:54.817410Z
                                   }
                                   ```
                                
                                </details>
                                """)
                        .version("1.0.0"))
                .addServersItem(new Server().url(serverUrl))
                .addSecurityItem(new SecurityRequirement().addList("BearerAuth"))
                .components(new Components()
                        .addSecuritySchemes(
                                "BearerAuth", new SecurityScheme()
                                        .name("Authorization")
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")
                                        .in(SecurityScheme.In.HEADER)
                        )
                );
    }
}