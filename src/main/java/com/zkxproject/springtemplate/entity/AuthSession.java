package com.zkxproject.springtemplate.entity;

import java.time.Instant;

/*
* 对话实体类
* 数据库中需要有对应的auth_session表
* 结合Jwt，实时控制用户会话是否有效
*
* */

public record AuthSession(
        String id,
        String subjectId,
        String role,
        Instant issuedAt,
        Instant expiresAt,
        Instant revokedAt
) {
}
