package com.linkor.server.global.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * JPA Auditing 활성화
 *
 * @CreatedDate, @LastModifiedDate 어노테이션이 정상 동작하도록 Auditing 기능을 활성화한다.
 */
@Configuration
@EnableJpaAuditing
public class JpaAuditingConfig {

}
