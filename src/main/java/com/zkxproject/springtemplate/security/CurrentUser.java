package com.zkxproject.springtemplate.security;


/*
* 这是我们自定义的Authentication里面的格式
* 存入了我们的userId sessionId role
* 在JwtAuthenticationFiler里面通过UsernamePasswordAuthenticationToken配置了
* principal 是我们的CurrentUser
* 可以直接通过@AuthenticationPrincipal CurrnetUser currentUser获取登录的信息
* */


public record CurrentUser(
        String userId,
        String sessionId,
        String role
) {
}
