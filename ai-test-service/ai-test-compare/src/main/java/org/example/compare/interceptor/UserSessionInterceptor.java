package org.example.compare.interceptor;

import org.example.compare.service.UserSessionService;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@Component
@ConditionalOnBean(UserSessionService.class)
public class UserSessionInterceptor implements HandlerInterceptor {

    private final UserSessionService userSessionService;

    public UserSessionInterceptor(UserSessionService userSessionService) {
        this.userSessionService = userSessionService;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        String token = request.getHeader("X-User-Token");
        String resolvedToken = userSessionService.getOrCreateToken(token);
        response.setHeader("X-User-Token", resolvedToken);
        request.setAttribute("userToken", resolvedToken);
        return true;
    }
}
