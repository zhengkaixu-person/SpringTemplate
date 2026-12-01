package com.zkxproject.springtemplate.security;

import com.zkxproject.springtemplate.entity.AuthSession;
import com.zkxproject.springtemplate.exception.BusinessException;
import com.zkxproject.springtemplate.service.JwtService;
import com.zkxproject.springtemplate.service.SessionService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

/*
* 这就是我需要的JWT过滤器，然后通过SecurityConfig 添加到普通过滤器前面
* */
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;

    private final SessionService sessionService;

    public JwtAuthenticationFilter(JwtService jwtService,
    SessionService sessionService) {
        this.jwtService = jwtService;
        this.sessionService=sessionService;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        String header = request.getHeader("Authorization");

        // 没带Token时交给后面的访问规则处理：
        // 公开接口可以访问，受保护接口返回401。
        if (header == null) {
            filterChain.doFilter(request, response);
            return;
        }

        if (!header.startsWith("Bearer ")) {
            writeUnauthorized(response);
            return;
        }

        String token = header.substring(7).trim();
        try {
            Claims claims = jwtService.parseToken(token);
            String sessionId = claims.get("sid",String.class);
            AuthSession authSession = sessionService.getAdminSession(sessionId);
            if (!claims.getSubject().equals(authSession.subjectId())
                    || !claims.get("role", String.class).equals(authSession.role())) {

                SecurityContextHolder.clearContext();
                writeUnauthorized(response);
                return;
            }

            CurrentUser user = new CurrentUser(
                    claims.getSubject(),
                    claims.get("sid", String.class),
                    claims.get("role", String.class)
            );

            var authorities = List.of(
                    new SimpleGrantedAuthority("ROLE_" + user.role())
            );

            var authentication =
                    new UsernamePasswordAuthenticationToken(
                            user,
                            null,
                            authorities
                    );

            var context = SecurityContextHolder.createEmptyContext();
            context.setAuthentication(authentication);
            SecurityContextHolder.setContext(context);

        }  catch (BusinessException exception) {
            SecurityContextHolder.clearContext();

            if (exception.getHttpStatus().value() == 401) {
                writeUnauthorized(response);
            } else {
                response.setStatus(HttpServletResponse.SC_SERVICE_UNAVAILABLE);
                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");
                response.getWriter().write("""
            {
              "code": 503,
              "message": "会话服务暂不可用，请稍后重试",
              "data": null
            }
            """);
            }
            return;
        } catch (JwtException | IllegalArgumentException exception) {
            SecurityContextHolder.clearContext();
            writeUnauthorized(response);
            return;
        }

        // 认证通过后继续执行，不把后续业务异常误当成JWT异常。
        filterChain.doFilter(request, response);
    }

    public static void writeUnauthorized(
            HttpServletResponse response) throws IOException {

        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        response.getWriter().write("""
            {
              "code": 401,
              "message": "未登录或Token无效、已过期",
              "data": null
            }
            """);
    }
}